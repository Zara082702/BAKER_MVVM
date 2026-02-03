package com.example.baker_mvvm;

public class CoffeeProduct {
    private final String name;
    private final String description;
    private final String price;
    private final int imageResId;

    public CoffeeProduct(String name, String description, String price, int imageResId) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.imageResId = imageResId;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getPrice() {
        return price;
    }

    public int getImageResId() {
        return imageResId;
    }
}
