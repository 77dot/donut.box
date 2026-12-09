package com.donutbox;

public abstract class DonutDecorator extends Donut {

    private Donut donut;

    public DonutDecorator(Donut donut) {
        this.donut = donut;
    }

    protected Donut getDonut() {
        return donut;
    }
}
