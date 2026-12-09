package com.donutbox;

public class AddDonutCommand implements Command {

    private DonutBox box;
    private Donut donut;

    public AddDonutCommand(DonutBox box, Donut donut) {
        this.box = box;
        this.donut = donut;
    }

    @Override
    public void execute() {
        box.addDonut(donut);
    }

    @Override
    public void undo() {
        box.removeLastDonut();
    }
}
