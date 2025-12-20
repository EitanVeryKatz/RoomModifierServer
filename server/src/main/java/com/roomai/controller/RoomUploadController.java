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

    private final StringHttpMessageConverter stringHttpMessageConverter;

    @Autowired
    private final RoomRepository roomRepository;
    private final PythonClientService pythonClientService;

    @PostMapping("/upload")
    public Room uploadRoom(@RequestParam("file") String file) {
        String imageUrl = file;//TODO: change to real url
        String FakeUrlForTesting = "http://storage.img";
        imageUrl = FakeUrlForTesting;
        log.info("{}:Received file at {}", imageUrl, java.time.LocalDateTime.now());
        //get imageUrlStringFrom file


        if(pythonClientService.startImageProcessing(imageUrl)){
            saveNewRoomToDb(imageUrl);
            return roomRepository.getRoomByBackgroundImageUrl(imageUrl).getFirst();
        }else{
            log.warn("{}:Failed to save room", imageUrl);
            return roomRepository.getRoomByBackgroundImageUrl(imageUrl).getFirst();
        }

    }

    private void saveNewRoomToDb(String imageUrl) {
        Room room = new Room();
        room.setBackgroundImageUrl(imageUrl);
        roomRepository.save(room);
    }
}