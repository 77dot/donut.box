package com.donutbox;

public class Dough extends MenuItem {

    private boolean vegan;

    public Dough(String name, double price, boolean vegan) {
        super(name, price);
        this.vegan = vegan;
    }

    public boolean isVegan() {
        return vegan;
    }

    public void setVegan(boolean vegan) {
        this.vegan = vegan;
    }
}
