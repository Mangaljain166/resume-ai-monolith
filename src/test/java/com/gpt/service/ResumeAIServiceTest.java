package com.gpt.service;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import com.gpt.services.ResumeAIService;

@ExtendWith(MockitoExtension.class)
class ResumeAIServiceTest {

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private ResumeAIService aiService;

    @Test
    void shouldReturnParsedJson() {

        Map<String, Object> mockResponse = new HashMap<>();
        mockResponse.put("response", "{\"name\":\"Mangal Jain\"}");

        ResponseEntity<Map> response =
                ResponseEntity.ok(mockResponse);

        when(restTemplate.postForEntity(
                anyString(),
                any(),
                eq(Map.class)
        )).thenReturn(response);

        String result = aiService.parseResume("resume text");

        assertTrue(result.contains("Mangal"));
    }
}

