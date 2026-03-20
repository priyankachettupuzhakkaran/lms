package com.priyanka.LMS.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.priyanka.LMS.models.Lesson;
import com.priyanka.LMS.models.Content;
import com.priyanka.LMS.repositories.ContentRepo;
import com.priyanka.LMS.repositories.LessonRepo;

import software.amazon.awssdk.awscore.exception.AwsServiceException;
import software.amazon.awssdk.core.ResponseInputStream;
import software.amazon.awssdk.core.exception.SdkClientException;
import software.amazon.awssdk.core.sync.RequestBody;

import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;
import software.amazon.awssdk.services.s3.model.InvalidObjectStateException;
import software.amazon.awssdk.services.s3.model.NoSuchKeyException;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.S3Exception;
@Service
public class AwsService {
	@Autowired
	private S3Client s3Client;
	@Value("${aws.s3.bucket-name}")
	private String bucketName;
	@Autowired
	private LessonRepo lessonRepo;
	@Autowired
	private ContentRepo contentRepo;

	public Content upload(MultipartFile file, int lessonId) {
		String originalFilename = file.getOriginalFilename() !=null ?file.getOriginalFilename():"file";
		String fileName = System.currentTimeMillis() +"_"+ originalFilename;
		PutObjectRequest putRequest = PutObjectRequest.builder().bucket(bucketName).key(fileName).contentType(file.getContentType()).build();
		try {
		s3Client.putObject(putRequest, RequestBody.fromBytes(file.getBytes()));
		}catch(Exception e) {
			System.out.println("reaching here");
			throw new RuntimeException("File upload failed", e);
		}
		Lesson lesson = lessonRepo.findById(lessonId).orElseThrow(()->new RuntimeException("no lesson found"));
		Content content = new Content();
		content.setFileName(originalFilename);
		content.setContentType(file.getContentType());
		content.setS3Key(fileName);
		content.setFileSize(file.getSize());
		content.setStorageType("AWS");
		content.setLesson(lesson);
		return contentRepo.save(content);
		
	}

	public ResponseInputStream<GetObjectResponse> download(int id) throws Exception {
		Content content = contentRepo.findById(id).orElseThrow(()->new RuntimeException("notfound"));
		
		GetObjectRequest getRequest = GetObjectRequest.builder().bucket(bucketName).key(content.getS3Key()).build();
		return s3Client.getObject(getRequest);
		
	}

}
