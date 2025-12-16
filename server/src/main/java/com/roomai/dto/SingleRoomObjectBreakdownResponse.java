package com.roomai.dto;

import lombok.Data; // Lombok חוסך לנו גטרים וסטרים
import java.util.List;

@Data
public class SingleRoomObjectBreakdownResponse {
    private String originalImageUrl;
    private String backgroundImageUrl; // תמונה עם רקע מוסר
    private List<DetectedItem> items; // רשימת הרהיטים שזוהו

    @Data
    public static class DetectedItem {
        private String label; // "sofa", "chair"
        private String imageUrl; // תמונה שקופה של הרהיט
        private int x;
        private int y;
    }
}
