package com.priyanka.LMS.services;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.priyanka.LMS.models.Course;
import com.priyanka.LMS.models.CourseCategory;
import com.priyanka.LMS.repositories.CourseCategoryRepo;
import com.priyanka.LMS.repositories.CourseRepo;
@Service
public class CourseServicewithBulkupload {
	@Autowired
		private CourseRepo courseRepo;
	@Autowired
		private CourseCategoryRepo categoryRepo;
	
		private AtomicLong saved = new AtomicLong(0);
		public void bulkUpload(MultipartFile file) throws IOException {
			int batchSize = 20;
			long rowCount = 0;
			try(BufferedReader br = new BufferedReader(new InputStreamReader(file.getInputStream()))){
			String line;
			Map<String, Integer> headerMap = new HashMap<>();
			String header = br.readLine();
			String[] headers = header.split(",");
			for(int i=0; i<headers.length; i++) {
				String cleanHeader = headers[i]
				        .replace("\uFEFF", "")   // remove BOM
				        .replace("\"", "")       // remove quotes
				        .trim()
				        .toLowerCase();
				headerMap.put(cleanHeader, i);
			}
			System.out.println(headerMap);
			while((line = br.readLine()) != null ) {
				System.out.println("now here");
				List<Course> courseChunk = new ArrayList<>();		
				try {
					String[] data = line.split(",");
				Course course = new Course();
				String title = data[headerMap.get("title")].replace("\"", "").trim();
				course.setTitle(title);
				course.setDescription(data[headerMap.get("description")].replace("\"", "").trim());
				
				int categoryId = Integer.parseInt(data[headerMap.get("category")].replace("\"", "").trim());
				CourseCategory category = categoryRepo.findById(categoryId).orElseThrow(()->new RuntimeException("Category not found"));
				course.setCategory(category);
				double price = Double.parseDouble(data[headerMap.get("price")].replace("\"", "").trim());
				course.setPrice(price);
				course.setStatus(data[headerMap.get("status")].replace("\"", "").trim());
				courseChunk.add(course);
				}
				catch(Exception e) {
					System.err.println("Skipping row bad data");
					
					continue;
				}
				if (courseChunk.size()>=batchSize) {
					processChunkAsync(new ArrayList<>(courseChunk));
					courseChunk.clear();
				}
				if (!courseChunk.isEmpty()) {
				processChunkAsync(new ArrayList<>(courseChunk));
			}
			
			
			
			}
			
			
		}catch (Exception e) {
			System.err.println("fatal error occured");
		}
		}
		@Async
		@Transactional("lmsTaskExecutor")
		private void processChunkAsync(List<Course> courseChunk) {
			courseRepo.saveAll(courseChunk);
			saved.addAndGet(courseChunk.size());
			
		}
}
