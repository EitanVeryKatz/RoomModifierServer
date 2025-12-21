package com.roomai.db.room;

import com.roomai.db.furniture.FurnitureItem;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "rooms")
@Data
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "roomId")
    private Long id;

    @Column(name = "projectId")
    private Long projectId;

    @Column(name = "backgroundImageUrl")
    private String backgroundImageUrl;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "roomId") // creates roomId FK column in furniture_items
    private List<FurnitureItem> furniture;


}
