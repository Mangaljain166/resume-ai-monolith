package com.gpt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.gpt.services.ResumeUploadService;

@RestController
@RequestMapping("/resume")
public class ResumeController {

    @Autowired
    private ResumeUploadService uploadService;

    @PostMapping("/upload")
    public ResponseEntity<String> upload(@RequestParam MultipartFile file) throws Exception {
        return ResponseEntity.ok(uploadService.processResume(file));
    }
}

