package com.gpt.services;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ResumeAIService {

    private final RestTemplate restTemplate = new RestTemplate();

    private static final String OLLAMA_URL =
            "http://localhost:11434/api/generate";

    public String parseResume(String resumeText) {

        String prompt = """
        Extract resume information and return ONLY valid JSON.

        {
          "name": "",
          "email": "",
          "phone": "",
          "skills": [],
          "experience": "",
          "education": "",
          "projects": []
        }

        Resume Text:
        """ + resumeText;

        Map<String, Object> request = new HashMap<>();
        request.put("model", "llama3");
        request.put("prompt", prompt);
        request.put("stream", false);

        ResponseEntity<Map> response =
                restTemplate.postForEntity(OLLAMA_URL, request, Map.class);

        return response.getBody().get("response").toString();
    }
}

