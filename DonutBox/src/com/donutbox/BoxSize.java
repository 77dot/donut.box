package com.donutbox;

public class BoxSize extends MenuItem {

    private int capacity;

    public BoxSize(String name, double price, int capacity) {
        super(name, price);
        this.capacity = capacity;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        if (capacity <= 0) {
            System.out.println("Capacity must be positive - capacity was not changed.");
            return;
        }
        this.capacity = capacity;
    }

    @Override
    public String getMenuText() {
        return getName() + ", " + capacity + " donuts (box fee $" + String.format("%.2f", getPrice()) + ")";
    }
}
