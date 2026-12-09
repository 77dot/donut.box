package com.donutbox;

public class KitchenDisplay implements OrderObserver {

    @Override
    public void onUpdate(String message) {
    }

    @Override
    public void onOrderPlaced(Order order) {
        System.out.println("[Kitchen] New order #" + order.getId() + ": prepare "
                + order.getBox().getCount() + " donuts in a " + order.getBox().getSize().getName().toLowerCase() + ".");
    }
}
