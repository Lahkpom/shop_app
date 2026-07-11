package com.shop_app;

public class Customer {
    private String name;
    private String size;

    private Clothing[] items;

    public Customer(String name, int measurement) {
        this.name = name;
        this.size = convertMeasurementToSize(measurement);
    }

    public void setName (String name) {
        this.name = name;
    }

    public String getName () {
        return this.name;
    }

    public void setSize (String size) {
        this.size = size;
    }

    public void setSize (int measurement) {
        setSize(convertMeasurementToSize(measurement));
    }

    private String convertMeasurementToSize (int measurement) {
        return switch (measurement) {
            case 1, 2, 3 -> "S";
            case 4, 5, 6 -> "M";
            case 7, 8, 9 -> "L";
            default      -> "XL";
        };
    }

    public String getSize () {
        return this.size;
    }

    public void addItems (Clothing[] items) {
        this.items = items;
    }

    public Clothing[] getItems () {
        return this.items;
    }

    public double getTotalClothingCost () {
        double total = 0;
        for (Clothing item : this.items) {
            total += item.getPrice();
        }
        return total;
    }
}
