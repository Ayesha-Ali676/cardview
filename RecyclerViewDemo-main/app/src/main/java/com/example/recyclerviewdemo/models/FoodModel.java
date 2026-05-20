package com.example.recyclerviewdemo.models;

/**
 * Model Class (FoodModel)
 * A model class acts as a template or blueprint for our data.
 * In this case, each item in our RecyclerView is a "Food" item,
 * which contains an image and a name.
 */
public class FoodModel {
    private int image; // Stores the resource ID of the image (e.g., R.drawable.burger)
    private String name; // Stores the name of the food item

    // Constructor: Used to initialize the object when we create it
    public FoodModel(int image, String name) {
        this.image = image;
        this.name = name;
    }

    // Getters and Setters: Used to securely access and modify the private variables
    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
