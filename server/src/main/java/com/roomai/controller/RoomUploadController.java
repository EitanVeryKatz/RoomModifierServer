package com.roomai.server.controller;

import com.roomai.dto.SingleRoomObjectBreakdownResponse;
import com.roomai.service.PythonAIService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/rooms")
@RequiredArgsConstructor // יוצר בנאי אוטומטית ל-Service (Lombok)
@CrossOrigin(origins = "*") // מאפשר ל-React לגשת לשרת
public class RoomUploadController {

    private final PythonAIService aiService;

    @PostMapping("/upload")
    public SingleRoomObjectBreakdownResponse uploadRoom(@RequestParam("file") MultipartFile file) {
        // 1. שלב ראשון: לשמור את הקובץ (כרגע נדלג ונשתמש בשם דמה)
        String fakeUrlForNow = "http://storage.com/" + file.getOriginalFilename();

        System.out.println("Received file: " + file.getOriginalFilename());

        // 2. שלב שני: לשלוח לפייתון ולקבל תשובה
        return aiService.processImage(fakeUrlForNow);
    }
}