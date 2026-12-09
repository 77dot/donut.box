package com.donutbox;

public interface OrderObserver {

    void onUpdate(String message);

    default void onOrderPlaced(Order order) {
    }
}
