package com.example.Word.To.PDF.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.Word.To.PDF.entity.FileRecord;
import com.example.Word.To.PDF.service.FileService;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/files")
public class FileController {
	
	@Autowired
	private FileService fileService;
	
	@PostMapping("/upload")
	public ResponseEntity<FileRecord> uploadFile(@RequestParam("file") MultipartFile file)
	{
		FileRecord saved=fileService.uploadAndConvert(file);
		return ResponseEntity.ok(saved);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<byte[]> downloadFile(@PathVariable Long id) throws IOException {
		byte[] pdfData = fileService.downloadPdf(id);
		return ResponseEntity.ok()
				.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=converted.pdf")
				.body(pdfData);
	}
	
	@GetMapping("/history")
	public ResponseEntity<List<FileRecord>> getHistory()
	{
		return ResponseEntity.ok(fileService.getHistory());
	}

}
