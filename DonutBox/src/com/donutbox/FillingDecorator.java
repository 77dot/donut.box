package com.donutbox;

public class FillingDecorator extends DonutDecorator {

    private Filling filling;

    public FillingDecorator(Donut donut, Filling filling) {
        super(donut);
        this.filling = filling;
    }

    @Override
    public String getDescription() {
        return getDonut().getDescription() + " filled with " + filling.getName().toLowerCase();
    }

    @Override
    public double getPrice() {
        return getDonut().getPrice() + filling.getPrice();
    }
}
