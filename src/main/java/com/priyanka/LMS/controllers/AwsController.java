package com.priyanka.LMS.controllers;

import org.springframework.http.HttpHeaders;

import org.springframework.http.MediaType;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.priyanka.LMS.models.Content;
import com.priyanka.LMS.repositories.ContentRepo;
import com.priyanka.LMS.services.AwsService;

import software.amazon.awssdk.core.ResponseInputStream;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;

@RestController
@RequestMapping("/api/files")
public class AwsController {
	@Autowired
	private AwsService service;
	@Autowired 
	private ContentRepo contentRepo;
	@PostMapping("/upload")
	public ResponseEntity<Content> uploadFile(@RequestParam MultipartFile file, @RequestParam int lessonId) {
		try {
		Content content = service.upload(file, lessonId);
		return ResponseEntity.ok(content);
		}
		catch(Exception e) {
			return ResponseEntity.internalServerError().build();
		}
	}
	@GetMapping("/download/{id}")
	public ResponseEntity<InputStreamResource> downloadFile(@PathVariable int id) throws Exception {
		ResponseInputStream<GetObjectResponse> response = service.download(id);
		Content content = contentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("File not found"));
		return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=\""+content.getFileName()+"\"")
		.contentType(MediaType.parseMediaType(content.getContentType())).body(new InputStreamResource(response));
		
	}

}
