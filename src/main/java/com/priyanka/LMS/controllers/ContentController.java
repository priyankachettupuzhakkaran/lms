//package com.priyanka.LMS.controllers;
//
//import java.io.IOException;
//import org.springframework.http.HttpHeaders;  // ✅ CORRECT
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.core.io.Resource;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//import org.springframework.web.multipart.MultipartFile;
//
//import com.priyanka.LMS.models.LessonContent;
//import com.priyanka.LMS.services.ContentService;
//
//@RestController
//@RequestMapping("/files")
//public class ContentController {
//	@Autowired
//	private ContentService contentService;
//	@PostMapping("/upload")
//	public ResponseEntity<LessonContent> upload(@RequestParam MultipartFile file, @RequestParam int lessonId) throws Exception{
//		LessonContent content = contentService.upload(file, lessonId);
//		return ResponseEntity.ok(content);
//	}
//	@GetMapping("download/{id}")
//	public ResponseEntity<Resource> download(@PathVariable int id) throws IOException {
//		Resource resource = contentService.download(id);
//		LessonContent content = contentService.getFileMetadata(id);
//		return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" +content.getFileName()+"\"")
//				.header(HttpHeaders.CONTENT_TYPE, content.getContentType())
//				.body(resource);
//	}
//}
