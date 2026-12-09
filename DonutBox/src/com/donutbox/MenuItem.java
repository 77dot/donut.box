package com.donutbox;

public class MenuItem {

    private String name;
    private double price;

    public MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            System.out.println("Invalid name - name was not changed.");
            return;
        }
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            System.out.println("Price cannot be negative - price was not changed.");
            return;
        }
        this.price = price;
    }

    public String getMenuText() {
        if (price == 0) {
            return name;
        }
        return name + " (+$" + String.format("%.2f", price) + ")";
    }
}
