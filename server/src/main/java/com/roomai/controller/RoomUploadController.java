package com.roomai.controller;

import com.roomai.db.room.Room;
import com.roomai.db.room.RoomRepository;
import com.roomai.service.ImageProcessingEngine;
import com.roomai.service.PythonClientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/rooms")
@RequiredArgsConstructor // יוצר בנאי אוטומטית ל-Service (Lombok)
@CrossOrigin(origins = "*") // מאפשר ל-React לגשת לשרת
public class RoomUploadController {

    private final RoomRepository roomRepository;
    private final ImageProcessingEngine pythonClientService;

    @PostMapping("/upload")
    public String uploadRoom(@RequestParam("file") String file) {
        String imageUrl = file;//TODO: change to real url
        String FakeUrlForTesting = "http://storage.img";
        imageUrl = FakeUrlForTesting;
        log.info("{}:Received file at {}", imageUrl, java.time.LocalDateTime.now());
        //get imageUrlStringFrom file
        return pythonClientService.startImageProcessing(imageUrl) ? imageUrl : "error";
    }

    @PostMapping("/python-callback")
    private void saveNewRoomToDb(@RequestBody Room response) {
        //Python generates a Room object with furniture and backgroundImageUrl
        roomRepository.save(response);
        log.info("New room created with id: {} at {}", response.getId(), java.time.LocalDateTime.now());
    }


}