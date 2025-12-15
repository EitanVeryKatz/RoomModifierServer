package com.roomai.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RoomDto {
    private int roomId;
    private String backgroundUrl;
    private List<ItemDto> items;

    public RoomDto() {}

    public RoomDto(int roomId, String backgroundUrl, List<ItemDto> items) {
        this.roomId = roomId;
        this.backgroundUrl = backgroundUrl;
        this.items = items;
    }

    public int getRoomId() {
        return roomId;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public String getBackgroundUrl() {
        return backgroundUrl;
    }

    public void setBackgroundUrl(String backgroundUrl) {
        this.backgroundUrl = backgroundUrl;
    }

    public List<ItemDto> getItems() {
        return items;
    }

    public void setItems(List<ItemDto> items) {
        this.items = items;
    }
}

