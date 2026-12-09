package com.donutbox;

public class CardPayment implements PaymentMethod {

    @Override
    public boolean pay(double amount) {
        String number = ConsoleUI.readText("Card number (16 digits):").replace(" ", "");
        if (!number.matches("\\d{16}")) {
            System.out.println("Invalid card number - payment declined.");
            return false;
        }
        System.out.println("Card ****" + number.substring(12) + " charged $" + String.format("%.2f", amount));
        return true;
    }
}
