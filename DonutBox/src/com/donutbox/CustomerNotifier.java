package com.donutbox;

public class CustomerNotifier implements OrderObserver {

    @Override
    public void onUpdate(String message) {
        System.out.println("[Notification] " + message);
    }

    @Override
    public void onOrderPlaced(Order order) {
        System.out.println("[Notification] Order #" + order.getId() + " has been placed. Thank you, "
                + order.getCustomerName() + "!");
    }
}
