package com.donutbox;

public class Filling extends MenuItem {

    private boolean containsDairy;

    public Filling(String name, double price, boolean containsDairy) {
        super(name, price);
        this.containsDairy = containsDairy;
    }

    public boolean isContainsDairy() {
        return containsDairy;
    }

    public void setContainsDairy(boolean containsDairy) {
        this.containsDairy = containsDairy;
    }

    public boolean isAllowedWith(Dough dough) {
        return !(containsDairy && dough.isVegan());
    }
}
