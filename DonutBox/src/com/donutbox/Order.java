package com.donutbox;

public class Order {

    private static int nextId = 1;

    private int id;
    private String customerName;
    private DonutBox box;
    private String status;

    public Order(String customerName, DonutBox box) {
        this.id = nextId++;
        this.customerName = customerName;
        this.box = box;
        this.status = "PENDING";
    }

    public int getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public DonutBox getBox() {
        return box;
    }

    public String getStatus() {
        return status;
    }

    public boolean checkout(PaymentMethod payment) {
        if (!box.isFull()) {
            System.out.println("The box is not full yet.");
            return false;
        }
        if (!payment.pay(box.getTotal())) {
            return false;
        }
        status = "PLACED";
        return true;
    }

    public void cancel() {
        status = "CANCELLED";
    }

    public void printReceipt() {
        System.out.println();
        System.out.println("--- Order #" + id + " for " + customerName + " [" + status + "] ---");
        box.print();
        System.out.println("TOTAL: $" + String.format("%.2f", box.getTotal()));
    }
}
