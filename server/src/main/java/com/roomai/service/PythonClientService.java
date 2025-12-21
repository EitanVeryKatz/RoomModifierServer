package com.roomai.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Slf4j
@Service // <--- הסבר 1
@Primary
public class PythonClientService implements ImageProcessingEngine {

    private final RestClient restClient;

    public PythonClientService(RestClient restClient) {
        this.restClient = restClient;
    }

    /**
     * שולח משימה לעיבוד.
     * @param imageUrl הלינק לתמונה
     */
    public boolean startImageProcessing(String imageUrl) {

        // יצירת הגוף שנשלח לפייתון (DTO פשוט או Map)
        var requestBody = java.util.Map.of(
                "url", imageUrl
        );
        try{
        ResponseEntity<Void> response = restClient.post()
                .uri("/api/process-async")
                .contentType(MediaType.APPLICATION_JSON)
                .body(requestBody)
                .retrieve()
                .toBodilessEntity();

        if (!response.getStatusCode().is2xxSuccessful()) {
            log.info("{}:{} response code {}", imageUrl, response.getStatusCode().value(), response.getStatusCode());
            return false;
        }

        log.info("{}:{} response code {}", imageUrl, response.getStatusCode().value(), response.getStatusCode());
        return true;
        }catch (Exception e){
            log.error("Error while sending image for processing: {}", e.getMessage());
            return false;
        }
    }
}