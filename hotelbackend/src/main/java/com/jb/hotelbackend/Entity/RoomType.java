package com.jb.hotelbackend.Entity;

public enum RoomType {
    SINGLE_ROOM(20),
    DOUBLE_ROOM(33),
    FAMILY_ROOM(25);

    private int pricePerDay;

    public int getPricePerDay() {
        return pricePerDay;
    }

    RoomType(int pricePerDay) {
        this.pricePerDay = pricePerDay;
    }
}
