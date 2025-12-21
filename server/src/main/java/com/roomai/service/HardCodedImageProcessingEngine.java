package com.roomai.service;

import com.roomai.db.room.Room;
import com.roomai.db.room.RoomFactory;
import com.roomai.db.room.RoomRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


@Service
@Primary
@Slf4j
public class HardCodedImageProcessingEngine implements ImageProcessingEngine {

    private final RoomRepository roomRepository;
    private final RoomFactory roomFactory;

    public HardCodedImageProcessingEngine(RoomRepository roomRepository, RoomFactory roomFactory) {
        this.roomFactory = roomFactory;
        this.roomRepository = roomRepository;
    }

    @Override
    public boolean startImageProcessing(String imageUrl) {

        log.info("using hard coded image processing engine for url: {}", imageUrl);
        Room room = roomFactory.createExampleRoom();
        Thread thread = new Thread(()-> {
            try {
                // Simulate processing time
                Thread.sleep(5000);
                log.info("service finished processing image: {}", imageUrl);
                roomRepository.save(room);
                log.info("New room created with id: {} at {}", room.getId(), java.time.LocalDateTime.now());
                //redirect to callback
            } catch (InterruptedException e) {
                log.error("Error during image processing simulation: {}", e.getMessage());
            }

        });
        thread.start();

        return true;
    }
}
