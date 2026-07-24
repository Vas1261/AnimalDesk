package com.example.resume;

import java.util.ArrayList;

public class Animal {
    private int id;
    private  String title;
    private int image;


    public Animal(int id, String title, int image) {
        this.id = id;
        this.title = title;
        this.image = image;
    }

    public Animal(ArrayList<String> doselist) {
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getImage() {
        return image;
    }
}
