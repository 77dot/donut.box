package com.donutbox;

public class PlainDonut extends Donut {

    private Dough dough;

    public PlainDonut(Dough dough) {
        this.dough = dough;
    }

    public Dough getDough() {
        return dough;
    }

    @Override
    public String getDescription() {
        return dough.getName() + " donut";
    }

    @Override
    public double getPrice() {
        return dough.getPrice();
    }
}
