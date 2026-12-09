# Sweet Rings Donut Studio

Object Oriented Programming (5COSC018C), Coursework 2 - group 50.

## Product type
**Donut box.** The customer chooses a box size, fills it with donuts that they build and customise
themselves (dough, filling, topping) and then pays for the order.

## How to run
Open the project in IntelliJ IDEA and run `com.donutbox.Main` (it contains `public static void main(String[] args)`).
All menus are answered by typing the number of an option and pressing Enter.

## Main features
- Box sizes: Mini (4 donuts), Standard (6) and Family (12). The box cannot be overfilled.
- Each donut is built step by step: dough (Classic, Chocolate, Vegan), then optional filling and topping.
- After every choice the customer gets a notification with the current donut description and price.
- Undo the last customisation (filling or topping) while building a donut, and undo the last donut added to the box.
- Mutually exclusive customisation: dairy fillings cannot be combined with vegan dough (they are hidden from the menu).
  A donut also has only one filling and one topping - choosing a new one replaces the old one.
- Payment imitation by card (16-digit number check) or cash (change is calculated).
- The kitchen screen is notified when an order is placed.
- Cancel an order, order several boxes in one session, and see a receipt for every order at the end.
- Wrong input (letters, numbers out of range) never crashes the program.

## Design patterns

### Creational - Builder (`DonutBuilder`)
A donut is made of several optional parts (dough, filling, topping) chosen one after another.
`DonutBuilder` collects the choices and creates the finished `Donut` only in `build()`, where it also checks
the rules (a donut needs dough, dairy filling is not allowed with vegan dough).
**Why:** it keeps the step-by-step creation and the checks in one place instead of a constructor with many
optional parameters, and it lets us show a preview of the donut after every step.

### Structural - Decorator (`DonutDecorator`, `FillingDecorator`, `ToppingDecorator`)
`PlainDonut` is wrapped by `FillingDecorator` and/or `ToppingDecorator`. Each decorator adds its own text to
`getDescription()` and its own price to `getPrice()`.
**Why:** extras are added to a donut at run time without creating a class for every combination
(for example a "ChocolateDonutWithJamAndSprinkles" class).

### Behavioural - Command (`Command`, `AddDonutCommand`, `ChooseFillingCommand`, `ChooseToppingCommand`, `CommandHistory`)
Every action that can be undone is an object with `execute()` and `undo()`. `CommandHistory` keeps them in a stack.
`ChooseFillingCommand` / `ChooseToppingCommand` remember the previous choice, so "Undo last customisation"
brings it back; `AddDonutCommand` removes the donut from the box on undo.
**Why:** undo works the same way for every kind of action and the menu code does not need to know the details.

Additional behavioural patterns:
- **Observer** (`OrderObserver`, `NotificationService`, `CustomerNotifier`, `KitchenDisplay`): the app sends
  every update to `NotificationService`, which informs all subscribed observers. The customer sees all
  notifications; the kitchen only reacts to placed orders. New receivers can be added without changing the app.
- **Strategy** (`PaymentMethod`, `CardPayment`, `CashPayment`): each payment method pays in its own way, and
  `Order.checkout()` works with any of them.

## OOP principles
- **Encapsulation:** all fields are private; data is changed only through public methods with validation
  (`MenuItem.setPrice()`, `BoxSize.setCapacity()`, `DonutBox.addDonut()`).
- **Inheritance:** `BoxSize`, `Dough`, `Filling` and `Topping` extend `MenuItem` and reuse its name, price and
  menu text; `PlainDonut` and `DonutDecorator` extend `Donut`; the two decorators extend `DonutDecorator`.
- **Abstraction:** abstract classes `Donut` and `DonutDecorator`, interfaces `Command`, `PaymentMethod` and
  `OrderObserver`. `DonutBox`, `Order` and `OrderApp` work only with these types.
- **Polymorphism:** one `Donut` variable holds a plain or a decorated donut and `getPrice()` / `getDescription()`
  give the right result; the same for `PaymentMethod.pay()`, `Command.undo()` and `OrderObserver.onOrderPlaced()`.

## Group members and Git usernames
| Student ID | Git username |
|------------|--------------|
| 00021028   | __________   |
| 00024691   | mohi-nur     |
| 00024641   | __________   |

## Files in this package
- Class diagram: `class_diagram_21028_24691_24641.png` (editable source: `class_diagram.drawio`)
- Git log screenshots: `git_log_21028_24691_24641_1.png` (and `_2` if needed)

## Additional notes and assumptions
- Prices are in US dollars and shown with two decimals.
- The empty box has a price (packaging), included in the total.
- The box must be full before the order can be paid.
- Payment is only an imitation: the card number is checked for format only and nothing is stored.
- Orders are kept in memory, so they are lost when the program is closed.
