package com.roomai.db.furniture;

import com.roomai.db.room.Room;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.Map;

@Entity
@Table(name = "furniture_items")
@Data
public class FurnitureItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long projectId;

    private String imageUrl;

    // נתוני מיקום וגודל
    private double positionX;
    private double positionY;
    private double width;
    private double height;
    private double rotation;
    private int zIndex;

    // הכלי החזק של פוסטגרס (JSONB)
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, Object> aiMetadata;

    // Link to the room this furniture belongs to (creates roomId FK column)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "roomId")
    private Room room;
}