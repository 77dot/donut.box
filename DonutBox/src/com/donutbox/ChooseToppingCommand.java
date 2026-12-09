package com.donutbox;

public class ChooseToppingCommand implements Command {

    private DonutBuilder builder;
    private Topping topping;
    private Topping previous;

    public ChooseToppingCommand(DonutBuilder builder, Topping topping) {
        this.builder = builder;
        this.topping = topping;
    }

    @Override
    public void execute() {
        previous = builder.getTopping();
        builder.setTopping(topping);
    }

    @Override
    public void undo() {
        builder.setTopping(previous);
    }
}
