package com.donutbox;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ConsoleUI {

    private static Scanner scanner = new Scanner(System.in);

    public static String readText(String prompt) {
        System.out.print(prompt + " ");
        return scanner.nextLine().trim();
    }

    public static int chooseOption(String title, List<String> options) {
        System.out.println();
        System.out.println(title);
        for (int i = 0; i < options.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + options.get(i));
        }
        while (true) {
            String text = readText(">");
            try {
                int number = Integer.parseInt(text);
                if (number >= 1 && number <= options.size()) {
                    return number - 1;
                }
            } catch (NumberFormatException e) {
            }
            System.out.println("Please enter a number from 1 to " + options.size() + ".");
        }
    }

    public static int chooseItem(String title, List<? extends MenuItem> items) {
        List<String> texts = new ArrayList<>();
        for (MenuItem item : items) {
            texts.add(item.getMenuText());
        }
        return chooseOption(title, texts);
    }
}
