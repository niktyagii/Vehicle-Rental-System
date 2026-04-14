package model;

import java.io.Serializable;

public class Vehicle implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private String name;
    private String type;       // Car / Bike / Scooty
    private double price;
    private boolean available;
    private String imagePath;

    // ✅ Default Constructor
    public Vehicle() { }

    // ✅ Parameterized Constructor
    public Vehicle(int id, String name, String type, double price, boolean available, String imagePath) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.price = price;
        this.available = available;
        this.imagePath = imagePath;
    }

    // ✅ GETTERS & SETTERS

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    // ✅ SHOW NAME IN DROPDOWN (IMPORTANT 🔥)
    @Override
    public String toString() {
        return id + " - " + name + " (₹" + price + ")";
    }
}