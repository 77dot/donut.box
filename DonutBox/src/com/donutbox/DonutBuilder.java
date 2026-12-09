package com.donutbox;

public class DonutBuilder {

    private Dough dough;
    private Filling filling;
    private Topping topping;

    public DonutBuilder setDough(Dough dough) {
        this.dough = dough;
        return this;
    }

    public DonutBuilder setFilling(Filling filling) {
        this.filling = filling;
        return this;
    }

    public DonutBuilder setTopping(Topping topping) {
        this.topping = topping;
        return this;
    }

    public Dough getDough() {
        return dough;
    }

    public Filling getFilling() {
        return filling;
    }

    public Topping getTopping() {
        return topping;
    }

    public Donut build() {
        if (dough == null) {
            throw new IllegalStateException("A donut needs dough.");
        }
        if (filling != null && !filling.isAllowedWith(dough)) {
            throw new IllegalStateException(filling.getName() + " cannot be used with " + dough.getName() + " dough.");
        }
        Donut donut = new PlainDonut(dough);
        if (filling != null && filling.getPrice() > 0) {
            donut = new FillingDecorator(donut, filling);
        }
        if (topping != null && topping.getPrice() > 0) {
            donut = new ToppingDecorator(donut, topping);
        }
        return donut;
    }
}
