package com.roomai.model;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ItemDto {
    private String id;
    private String type;
    private String imageUrl;
    private Position position;
    private Dimensions dimensions;
    private int rotation;

    public ItemDto() {}

    public ItemDto(String id, String type, String imageUrl, Position position, Dimensions dimensions, int rotation) {
        this.id = id;
        this.type = type;
        this.imageUrl = imageUrl;
        this.position = position;
        this.dimensions = dimensions;
        this.rotation = rotation;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public Dimensions getDimensions() {
        return dimensions;
    }

    public void setDimensions(Dimensions dimensions) {
        this.dimensions = dimensions;
    }

    public int getRotation() {
        return rotation;
    }

    public void setRotation(int rotation) {
        this.rotation = rotation;
    }
}

