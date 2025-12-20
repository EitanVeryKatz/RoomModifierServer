package com.roomai.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Slf4j
@Service // <--- הסבר 1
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

        ResponseEntity<Void> response = restClient.post()
                .uri("/api/process-async")
                .contentType(MediaType.APPLICATION_JSON)
                .body(requestBody)
                .retrieve() // <--- הסבר 2

                // טיפול בשגיאות (4xx, 5xx)
                .onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
                    log.info("{}:not Received response code {}", imageUrl, res.getStatusCode());
                })
                .onStatus(HttpStatusCode::is5xxServerError, (req, res) -> {
                    log.info("{}:Server error response code {}", imageUrl, res.getStatusCode());
                })

                // אנחנו מצפים לתשובה ריקה (רק סטטוס 200), לכן toBodilessEntity
                .toBodilessEntity(); // <--- הסבר 3

        // וידוא נוסף (אופציונלי, כי onStatus כבר תפס שגיאות)
        if (!response.getStatusCode().is2xxSuccessful()) {
            log.info("{}:{} response code {}", imageUrl, response.getStatusCode().value(), response.getStatusCode());
            return false;
        }
        log.info("{}:{} response code {}", imageUrl, response.getStatusCode().value(), response.getStatusCode());
        return true;
    }
}