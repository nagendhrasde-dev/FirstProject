package com.example.Word.To.PDF.service;

import org.docx4j.Docx4J;
import org.docx4j.openpackaging.packages.WordprocessingMLPackage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.Word.To.PDF.entity.FileRecord;
import com.example.Word.To.PDF.repository.FileRecordRepository;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class FileService {

    @Autowired
    private FileRecordRepository fileRepo;

    public FileRecord uploadAndConvert(MultipartFile file) {
        if (file.isEmpty()) {
            throw new IllegalArgumentException("File is empty");
        }
        if (!file.getOriginalFilename().endsWith(".docx")) {
            throw new IllegalArgumentException("Only .docx files allowed");
        }

        FileRecord record = new FileRecord();
        record.setOriginalFileName(file.getOriginalFilename());
        record.setUploadTime(LocalDateTime.now());

        try {
            String uploadDir = "uploads/";
            Files.createDirectories(Paths.get(uploadDir));

            // Save original DOCX
            String originalPath = uploadDir + file.getOriginalFilename();
            Files.copy(file.getInputStream(), Paths.get(originalPath), StandardCopyOption.REPLACE_EXISTING);

            // Convert to PDF
            String pdfName = file.getOriginalFilename().replace(".docx", ".pdf");
            String pdfPath = uploadDir + pdfName;

            WordprocessingMLPackage wordMLPackage = WordprocessingMLPackage.load(new File(originalPath));

            try (FileOutputStream os = new FileOutputStream(pdfPath)) {
                // Directly convert to PDF (no PdfSettings needed)
                Docx4J.toPDF(wordMLPackage, os);
            }

            record.setConvertedFileName(pdfName);
            record.setFilePath(pdfPath);
            record.setStatus("SUCCESS");

        } catch (Exception e) {
            record.setStatus("FAILED");
            record.setFilePath(null);
            record.setConvertedFileName(null);
            throw new RuntimeException("Conversion failed: " + e.getMessage(), e);
        }

        return fileRepo.save(record);
    }

    public byte[] downloadPdf(Long id) throws IOException {
        FileRecord record = fileRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("File not found"));
        Path path = Paths.get(record.getFilePath());
        return Files.readAllBytes(path);
    }

    public List<FileRecord> getHistory() {
        return fileRepo.findAll();
    }
}