package com.donutbox;

public class CashPayment implements PaymentMethod {

    @Override
    public boolean pay(double amount) {
        String text = ConsoleUI.readText("Total is $" + String.format("%.2f", amount) + ". Cash given:");
        double given;
        try {
            given = Double.parseDouble(text);
        } catch (NumberFormatException e) {
            System.out.println("That is not a number - payment declined.");
            return false;
        }
        if (given < amount) {
            System.out.println("Not enough cash - payment declined.");
            return false;
        }
        System.out.println("Accepted. Your change: $" + String.format("%.2f", given - amount));
        return true;
    }
}
