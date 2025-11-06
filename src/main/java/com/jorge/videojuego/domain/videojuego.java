package com.jorge.videojuego.domain;

public class videojuego {
     
    private String title;
    private String gender;
    private double price;
    private String image;
    
    public videojuego() {
    }

    public videojuego(String title, String gender, double price, String image) {
        this.title = title;
        this.gender = gender;
        this.price = price;
        this.image = image;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}
