package com.roomai.service;

import com.roomai.dto.SingleRoomObjectBreakdownResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

@Service
public class PythonAIService {
    private final RestClient restClient;

    public PythonAIService() {
        String pythonServerUrl = "http://localhost:5000";
        this.restClient = RestClient.builder()
                .baseUrl(pythonServerUrl)
                .build();
    }

    public SingleRoomObjectBreakdownResponse processImage(String imageUrl) {
        // כאן אנחנו שולחים בקשת POST לפייתון
        // ומצפים לקבל בחזרה את האובייקט AnalysisResponse
        return restClient.post()
                .uri("/analyze") // הכתובת בפייתון
                .body(imageUrl)  // שולחים את ה-URL של התמונה
                .retrieve()
                .body(SingleRoomObjectBreakdownResponse.class); // המרת ה-JSON לתשובה בג'אווה
    }
}
