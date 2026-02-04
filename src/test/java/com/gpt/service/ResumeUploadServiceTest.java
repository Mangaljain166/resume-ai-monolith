package com.gpt.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import com.gpt.services.ResumeAIService;
import com.gpt.services.ResumeTextExtractService;
import com.gpt.services.ResumeUploadService;

@ExtendWith(MockitoExtension.class)
class ResumeUploadServiceTest {

    @Mock
    private ResumeTextExtractService textExtractService;

    @Mock
    private ResumeAIService aiService;

    @InjectMocks
    private ResumeUploadService uploadService;

    @Test
    void shouldProcessResumeSuccessfully() throws Exception {

        MultipartFile file =
                new MockMultipartFile(
                        "file",
                        "resume.pdf",
                        "application/pdf",
                        "dummy content".getBytes()
                );

        when(textExtractService.extractText(file))
                .thenReturn("Resume text");

        when(aiService.parseResume("Resume text"))
                .thenReturn("{\"name\":\"Mangal\"}");

        String result = uploadService.processResume(file);

        assertNotNull(result);
        assertTrue(result.contains("Mangal"));

        verify(textExtractService).extractText(file);
        verify(aiService).parseResume("Resume text");
    }
}

