package com.roomai.controller;
import com.roomai.db.furniture.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/furniture") // הכתובת הבסיסית: http://localhost:8080/api/furniture
@CrossOrigin(origins = "*") // מאפשר לאתר (React/Angular) לגשת לשרת בלי חסימות אבטחה
public class FurnitureDBController {

    @Autowired
    private FurnitureItemRepository furnitureRepository;

    @PostMapping
    public FurnitureItem saveFurniture(@RequestBody FurnitureItem item) {
        return furnitureRepository.save(item);
    }


    @GetMapping("/project/{projectId}")
    public List<FurnitureItem> getFurnitureByProject(@PathVariable Long projectId) {
        return furnitureRepository.findByProjectId(projectId);
    }
}
