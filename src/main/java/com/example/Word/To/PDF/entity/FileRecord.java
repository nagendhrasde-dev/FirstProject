package com.example.Word.To.PDF.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class FileRecord {
	
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;

private String originalFileName;
private String convertedFileName;
private String status;  // SUCCESS / FAILED
private LocalDateTime uploadTime;
private String filePath; // location in server


public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public String getOriginalFileName() {
	return originalFileName;
}
public void setOriginalFileName(String originalFileName) {
	this.originalFileName = originalFileName;
}
public String getConvertedFileName() {
	return convertedFileName;
}
public void setConvertedFileName(String convertedFileName) {
	this.convertedFileName = convertedFileName;
}
public String getStatus() {
	return status;
}
public void setStatus(String status) {
	this.status = status;
}
public LocalDateTime getUploadTime() {
	return uploadTime;
}
public void setUploadTime(LocalDateTime uploadTime) {
	this.uploadTime = uploadTime;
}
public String getFilePath() {
	return filePath;
}
public void setFilePath(String filePath) {
	this.filePath = filePath;
}

}
