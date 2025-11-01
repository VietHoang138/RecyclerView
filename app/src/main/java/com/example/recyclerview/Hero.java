package com.example.recyclerview;

public class Hero {
    private String name;
    private int image;

    public Hero(String name, int image) {
        this.name = name;
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public int getImage() {
        return image;
    }
}
