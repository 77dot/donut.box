package com.donutbox;

import java.util.ArrayList;
import java.util.List;

public class Menu {

    private List<BoxSize> boxSizes = new ArrayList<>();
    private List<Dough> doughs = new ArrayList<>();
    private List<Filling> fillings = new ArrayList<>();
    private List<Topping> toppings = new ArrayList<>();

    public Menu() {
        boxSizes.add(new BoxSize("Mini box", 1.00, 4));
        boxSizes.add(new BoxSize("Standard box", 1.50, 6));
        boxSizes.add(new BoxSize("Family box", 2.50, 12));

        doughs.add(new Dough("Classic", 1.00, false));
        doughs.add(new Dough("Chocolate", 1.20, false));
        doughs.add(new Dough("Vegan", 1.30, true));

        fillings.add(new Filling("No filling", 0.00, false));
        fillings.add(new Filling("Strawberry jam", 0.30, false));
        fillings.add(new Filling("Vanilla custard", 0.40, true));
        fillings.add(new Filling("Chocolate cream", 0.40, true));
        fillings.add(new Filling("Peanut butter", 0.50, false));

        toppings.add(new Topping("No topping", 0.00));
        toppings.add(new Topping("Sugar glaze", 0.20));
        toppings.add(new Topping("Rainbow sprinkles", 0.25));
        toppings.add(new Topping("Crushed hazelnuts", 0.35));
    }

    public List<BoxSize> getBoxSizes() {
        return boxSizes;
    }

    public List<Dough> getDoughs() {
        return doughs;
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    public List<Filling> getFillingsFor(Dough dough) {
        List<Filling> allowed = new ArrayList<>();
        for (Filling filling : fillings) {
            if (filling.isAllowedWith(dough)) {
                allowed.add(filling);
            }
        }
        return allowed;
    }
}
