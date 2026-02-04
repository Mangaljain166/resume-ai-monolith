package com.gpt.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ResumeUploadService {

    @Autowired
    private ResumeTextExtractService textExtractService;

    @Autowired
    private ResumeAIService aiService;

    public String processResume(MultipartFile file) throws Exception {

        // 1. Extract text
        String resumeText = textExtractService.extractText(file);

        // 2. Send to AI
        return aiService.parseResume(resumeText);
    }
}

