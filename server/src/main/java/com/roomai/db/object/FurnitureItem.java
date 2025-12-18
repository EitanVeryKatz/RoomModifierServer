package com.roomai.db.object;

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
}