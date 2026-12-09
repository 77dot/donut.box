package com.donutbox;

import java.util.NoSuchElementException;

public class Main {
    public static void main(String[] args) {
        try {
            new OrderApp().run();
        } catch (NoSuchElementException e) {
            System.out.println();
            System.out.println("Input closed. Goodbye!");
        }
    }
}
