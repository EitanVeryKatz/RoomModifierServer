package com.roomai;

import com.roomai.db.furniture.FurnitureItem;
import com.roomai.db.furniture.FurnitureItemRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import jakarta.transaction.Transactional;
import java.util.Map;

@SpringBootTest
class FurnitureTests {

    @Autowired
    private FurnitureItemRepository furnitureRepository;

    @Test
    @Transactional
    @Rollback(false)
    void testSaveFurnitureWithAiData() {
        FurnitureItem sofa = new FurnitureItem();
        sofa.setProjectId(101L);
        sofa.setImageUrl("http://fake-url/sofa.png");

        // נתונים שה-AI יחזיר לנו בעתיד
        Map<String, Object> aiData = Map.of(
                "confidence", 0.98,
                "style", "Vintage",
                "detected_material", "Velvet"
        );
        sofa.setAiMetadata(aiData);

        furnitureRepository.save(sofa);
        System.out.println("Saved furniture with JSON data!");
    }
}