package com.donutbox;

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private List<OrderObserver> observers = new ArrayList<>();

    public void subscribe(OrderObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void unsubscribe(OrderObserver observer) {
        observers.remove(observer);
    }

    public void notifyUpdate(String message) {
        for (OrderObserver observer : observers) {
            observer.onUpdate(message);
        }
    }

    public void notifyOrderPlaced(Order order) {
        for (OrderObserver observer : observers) {
            observer.onOrderPlaced(order);
        }
    }
}
