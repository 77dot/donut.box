package com.donutbox;

import java.util.ArrayList;
import java.util.List;

public class DonutBox {

    private BoxSize size;
    private List<Donut> donuts = new ArrayList<>();

    public DonutBox(BoxSize size) {
        this.size = size;
    }

    public BoxSize getSize() {
        return size;
    }

    public int getCount() {
        return donuts.size();
    }

    public boolean isFull() {
        return donuts.size() == size.getCapacity();
    }

    public void addDonut(Donut donut) {
        if (isFull()) {
            System.out.println("The box is already full - donut was not added.");
            return;
        }
        donuts.add(donut);
    }

    public void removeLastDonut() {
        if (donuts.isEmpty()) {
            System.out.println("The box is empty - nothing to remove.");
            return;
        }
        donuts.remove(donuts.size() - 1);
    }

    public double getTotal() {
        double total = size.getPrice();
        for (Donut donut : donuts) {
            total += donut.getPrice();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public void print() {
        System.out.println(size.getName() + " (" + donuts.size() + "/" + size.getCapacity() + ")");
        for (int i = 0; i < donuts.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + donuts.get(i).getDescription()
                    + " - $" + String.format("%.2f", donuts.get(i).getPrice()));
        }
    }
}
