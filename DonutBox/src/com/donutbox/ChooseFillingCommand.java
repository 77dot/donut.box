package com.donutbox;

public class ChooseFillingCommand implements Command {

    private DonutBuilder builder;
    private Filling filling;
    private Filling previous;

    public ChooseFillingCommand(DonutBuilder builder, Filling filling) {
        this.builder = builder;
        this.filling = filling;
    }

    @Override
    public void execute() {
        previous = builder.getFilling();
        builder.setFilling(filling);
    }

    @Override
    public void undo() {
        builder.setFilling(previous);
    }
}
