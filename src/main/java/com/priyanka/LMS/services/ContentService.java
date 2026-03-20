//package com.priyanka.LMS.services;
//
//
//import java.io.File;
//import java.io.IOException;
//import java.nio.file.Files;
//import java.nio.file.Path;
//import java.nio.file.Paths;
//import java.nio.file.StandardCopyOption;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.core.io.Resource;
//import org.springframework.core.io.UrlResource;
//
//import org.springframework.stereotype.Service;
//import org.springframework.web.multipart.MultipartFile;
//
//
//import com.priyanka.LMS.models.LessonContent;
//import com.priyanka.LMS.repositories.ContentRepo;
//import com.priyanka.LMS.repositories.LessonRepo;
//@Service
//public class ContentService {
//	@Value("${file.upload-dir}")
//	private String uploadDir;
//	@Autowired
//	private LessonRepo lessonRepo;
//	@Autowired
//	private ContentRepo contentRepo;
//	public LessonContent upload(MultipartFile file, int lessonId) throws IOException {
//		String originalName = file.getOriginalFilename() !=null? file.getOriginalFilename() :"file";
//		String fileName = System.currentTimeMillis() + "_"+ originalName;
//		File directory = new File(uploadDir);
//		if (!directory.exists() && !directory.mkdirs()) {
//			throw new RuntimeException("Could not create upload directory");
//		}
//		Path path = Paths.get(uploadDir).resolve(fileName);
//		Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
//		LessonContent content = new LessonContent();
//		content.setFileName(fileName);
//		content.setContentType(
//			    file.getContentType() != null ? file.getContentType() : "unknown"
//			);
//		content.setFilePath(path.toString());
//		content.setFileSize(file.getSize());
//		content.setLesson(lessonRepo.findById(lessonId).orElseThrow(()->new RuntimeException("lesson not found")));
//		content.setStorageType("local");
//		return contentRepo.save(content);
//	}
//	public Resource download(int id) throws IOException{
//		LessonContent content = contentRepo.findById(id).orElseThrow(()->new RuntimeException("content not found"));
//		Path path = Paths.get(content.getFilePath());
//		Resource resource = new UrlResource(path.toUri());
//		if (!resource.exists() || !resource.isReadable()) {
//            throw new RuntimeException("File not readable");
//        }
//		return resource;
//		
//	}
//	  public LessonContent getFileMetadata(int id) {
//	        return contentRepo.findById(id)
//	                .orElseThrow(() -> new RuntimeException("File not found"));
//	    }
//}
