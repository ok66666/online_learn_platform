package com.edu.ocr.service;


import org.springframework.web.multipart.MultipartFile;

public interface OcrService {
    String characterRecognize(MultipartFile file) throws Exception;
}
