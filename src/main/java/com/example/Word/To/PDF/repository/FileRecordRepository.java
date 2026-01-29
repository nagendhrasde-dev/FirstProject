package com.example.Word.To.PDF.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Word.To.PDF.entity.FileRecord;

@Repository
public interface FileRecordRepository extends JpaRepository<FileRecord, Long> {

}
