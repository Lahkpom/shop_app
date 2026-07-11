package com.shop_app;

public class Clothing implements Comparable<Clothing>{
    public static final double MIN_PRICE   = 10;
    public static final double TAX_RATE    = .2;

    private String description;
    private double price;
    private String size = "M";

    public Clothing(String description, double price) {
        this.description    = description;
        this.price          = price;
    }

    public Clothing(String description, double price, String size) {
        this.description    = description;
        this.price          = price;
        this. size          = size;
    }

    @Override
    public String toString () {
        return "Item: " + this.getDescription() + ", $" + this.getPrice() + ", size: " + this.getSize();
    }

    @Override
    public int compareTo (Clothing obj) {
        return this.description.compareTo(obj.description);
    }

    public void setDescription (String description) {
        this.description = description;
    }

    public String getDescription () {
        return this.description;
    }

    public void setPrice (double price) {
        this.price = Math.max(price, MIN_PRICE);
    }

    public double getPrice () {
        return this.price + (this.price * TAX_RATE);
    }

    public void setSize (String size) {
        this.size = size;
    }

    public String getSize () {
        return this.size;
    }
}
