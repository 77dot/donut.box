package com.donutbox;

import java.util.ArrayList;
import java.util.List;

public class OrderApp {

    private Menu menu = new Menu();
    private List<Order> orders = new ArrayList<>();
    private NotificationService notifications = new NotificationService();

    public OrderApp() {
        notifications.subscribe(new CustomerNotifier());
        notifications.subscribe(new KitchenDisplay());
    }

    public void run() {
        System.out.println("Welcome to Sweet Rings Donut Studio! Build your own donut box.");
        String name = ConsoleUI.readText("Your name:");
        if (name.isBlank()) {
            name = "Guest";
        }

        boolean again = true;
        while (again) {
            orders.add(takeOrder(name));
            again = ConsoleUI.readText("Order another box? (y/n)").equalsIgnoreCase("y");
        }

        for (Order order : orders) {
            order.printReceipt();
        }
        System.out.println();
        System.out.println("Thank you, " + name + "! Goodbye.");
    }

    private Order takeOrder(String name) {
        int sizeIndex = ConsoleUI.chooseItem("Choose your box size:", menu.getBoxSizes());
        DonutBox box = new DonutBox(menu.getBoxSizes().get(sizeIndex));
        Order order = new Order(name, box);
        CommandHistory history = new CommandHistory();
        notifications.notifyUpdate("Box selected: " + box.getSize().getName() + " for " + box.getSize().getCapacity()
                + " donuts. Total: $" + String.format("%.2f", box.getTotal()));

        List<String> actions = new ArrayList<>();
        actions.add("Add a donut to the box");
        actions.add("Undo last donut");
        actions.add("Pay and place the order");
        actions.add("Cancel the order");

        while (order.getStatus().equals("PENDING")) {
            String title = "Box " + box.getCount() + "/" + box.getSize().getCapacity()
                    + ", total $" + String.format("%.2f", box.getTotal()) + ". What next?";
            int action = ConsoleUI.chooseOption(title, actions);
            switch (action) {
                case 0:
                    addDonut(box, history);
                    break;
                case 1:
                    if (history.undoLast()) {
                        notifications.notifyUpdate("Last donut removed from the box. Total: $"
                                + String.format("%.2f", box.getTotal()));
                    } else {
                        System.out.println("Nothing to undo.");
                    }
                    break;
                case 2:
                    checkout(order);
                    break;
                case 3:
                    order.cancel();
                    notifications.notifyUpdate("Order #" + order.getId() + " has been cancelled.");
                    break;
            }
        }
        return order;
    }

    private void addDonut(DonutBox box, CommandHistory history) {
        if (box.isFull()) {
            System.out.println("The box is full. Undo a donut or proceed to payment.");
            return;
        }
        Dough dough = menu.getDoughs().get(ConsoleUI.chooseItem("Choose the dough:", menu.getDoughs()));
        DonutBuilder builder = new DonutBuilder().setDough(dough);
        CommandHistory changes = new CommandHistory();
        notifyDonut("Dough chosen", builder);
        if (dough.isVegan()) {
            System.out.println("Dairy fillings are hidden for vegan dough.");
        }

        List<String> actions = new ArrayList<>();
        actions.add("Choose a filling");
        actions.add("Choose a topping");
        actions.add("Undo last customisation");
        actions.add("Put this donut in the box");
        actions.add("Discard this donut");

        while (true) {
            int action = ConsoleUI.chooseOption("Customise your donut:", actions);
            switch (action) {
                case 0:
                    List<Filling> fillings = menu.getFillingsFor(dough);
                    Filling filling = fillings.get(ConsoleUI.chooseItem("Choose the filling:", fillings));
                    changes.run(new ChooseFillingCommand(builder, filling));
                    notifyDonut("Filling chosen: " + filling.getName().toLowerCase(), builder);
                    break;
                case 1:
                    Topping topping = menu.getToppings().get(ConsoleUI.chooseItem("Choose the topping:", menu.getToppings()));
                    changes.run(new ChooseToppingCommand(builder, topping));
                    notifyDonut("Topping chosen: " + topping.getName().toLowerCase(), builder);
                    break;
                case 2:
                    if (changes.undoLast()) {
                        notifyDonut("Last customisation undone", builder);
                    } else {
                        System.out.println("Nothing to undo - only the dough is chosen.");
                    }
                    break;
                case 3:
                    Donut donut = builder.build();
                    history.run(new AddDonutCommand(box, donut));
                    notifications.notifyUpdate("Added to the box: " + donut.getDescription() + " ($"
                            + String.format("%.2f", donut.getPrice()) + "). Box " + box.getCount() + "/"
                            + box.getSize().getCapacity() + ", total: $" + String.format("%.2f", box.getTotal()));
                    return;
                case 4:
                    System.out.println("Donut discarded.");
                    return;
            }
        }
    }

    private void notifyDonut(String change, DonutBuilder builder) {
        Donut preview = builder.build();
        notifications.notifyUpdate(change + ". Your donut: " + preview.getDescription()
                + " - $" + String.format("%.2f", preview.getPrice()));
    }

    private void checkout(Order order) {
        DonutBox box = order.getBox();
        if (!box.isFull()) {
            System.out.println("Please fill the box first (" + box.getCount() + "/" + box.getSize().getCapacity() + ").");
            return;
        }
        List<String> methods = new ArrayList<>();
        methods.add("Card");
        methods.add("Cash");
        PaymentMethod payment;
        if (ConsoleUI.chooseOption("Choose payment method:", methods) == 0) {
            payment = new CardPayment();
        } else {
            payment = new CashPayment();
        }
        if (order.checkout(payment)) {
            notifications.notifyOrderPlaced(order);
        } else {
            notifications.notifyUpdate("Payment failed. You can try again.");
        }
    }
}
