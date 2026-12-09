package com.donutbox;

public class ToppingDecorator extends DonutDecorator {

    private Topping topping;

    public ToppingDecorator(Donut donut, Topping topping) {
        super(donut);
        this.topping = topping;
    }

    @Override
    public String getDescription() {
        return getDonut().getDescription() + " topped with " + topping.getName().toLowerCase();
    }

    @Override
    public double getPrice() {
        return getDonut().getPrice() + topping.getPrice();
    }
}
