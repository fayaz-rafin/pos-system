package org.example.possystem.repo;

import org.example.possystem.domain.menu.Category;
import org.example.possystem.domain.menu.Drink;
import org.example.possystem.domain.menu.Food;
import org.example.possystem.domain.menu.MenuItem;
import org.example.possystem.util.IdGenerator;
import org.example.possystem.util.Money;

import java.util.List;
import java.util.Optional;

import static org.example.possystem.util.IdGenerator.newID;

public class InMemoryMenuRepository implements MenuRepository{

    private final List<MenuItem> menuItems = List.of(

            //Hot Coffee
            new Drink(newID(), "Cortado", Category.HOT_COFFEES, Money.ofDollars(5.72)),
            new Drink(newID(), "Brown Sugar Oatmilk Cortado", Category.HOT_COFFEES, Money.ofDollars(6.26)),
            new Drink(newID(), "Caffè Americano", Category.HOT_COFFEES, Money.ofDollars(5.71)),
            new Drink(newID(), "Featured Blonde – Single-Origin Ethiopia", Category.HOT_COFFEES, Money.ofDollars(3.97)),
            new Drink(newID(), "Pike Place® Roast", Category.HOT_COFFEES, Money.ofDollars(3.97)),
            new Drink(newID(), "Featured Dark Roast", Category.HOT_COFFEES, Money.ofDollars(3.97)),
            new Drink(newID(), "Decaf Pike Place® Roast", Category.HOT_COFFEES, Money.ofDollars(3.97)),
            new Drink(newID(), "Caffè Misto", Category.HOT_COFFEES, Money.ofDollars(4.84)),
            new Drink(newID(), "Cappuccino", Category.HOT_COFFEES, Money.ofDollars(6.48)),
            new Drink(newID(), "Espresso", Category.HOT_COFFEES, Money.ofDollars(3.76)),
            new Drink(newID(), "Espresso Con Panna", Category.HOT_COFFEES, Money.ofDollars(3.87)),
            new Drink(newID(), "Flat White", Category.HOT_COFFEES, Money.ofDollars(6.80)),
            new Drink(newID(), "Honey Almondmilk Flat White", Category.HOT_COFFEES, Money.ofDollars(6.70)),
            new Drink(newID(), "Pistachio Latte", Category.HOT_COFFEES, Money.ofDollars(7.89)),
            new Drink(newID(), "Gingerbread Latte", Category.HOT_COFFEES, Money.ofDollars(7.89)),
            new Drink(newID(), "Caffè Latte", Category.HOT_COFFEES, Money.ofDollars(6.48)),
            new Drink(newID(), "Cinnamon Dolce Latte", Category.HOT_COFFEES, Money.ofDollars(7.24)),
            new Drink(newID(), "Starbucks® Blonde Vanilla Latte", Category.HOT_COFFEES, Money.ofDollars(7.24)),
            new Drink(newID(), "Caramel Macchiato", Category.HOT_COFFEES, Money.ofDollars(7.02)),
            new Drink(newID(), "Espresso Macchiato", Category.HOT_COFFEES, Money.ofDollars(3.87)),
            new Drink(newID(), "Peppermint Mocha", Category.HOT_COFFEES, Money.ofDollars(7.89)),
            new Drink(newID(), "Caffè Mocha", Category.HOT_COFFEES, Money.ofDollars(7.35)),
            new Drink(newID(), "White Chocolate Mocha", Category.HOT_COFFEES, Money.ofDollars(7.24)),
            new Drink(newID(), "Coffee Traveler – Veranda Blend®", Category.HOT_COFFEES, Money.ofDollars(21.78)),
            new Drink(newID(), "Coffee Traveler – Pike Place® Roast", Category.HOT_COFFEES, Money.ofDollars(21.78)),
            new Drink(newID(), "Coffee Traveler – Dark Roast", Category.HOT_COFFEES, Money.ofDollars(21.78)),
            new Drink(newID(), "Coffee Traveler – Decaf Pike Place® Roast", Category.HOT_COFFEES, Money.ofDollars(21.78)),

            // Cold Coffee
            new Drink(newID(), "Iced Caffè Americano", Category.COLD_COFFEES, Money.ofDollars(5.17)),
            new Drink(newID(), "Iced Coffee", Category.COLD_COFFEES, Money.ofDollars(4.95)),
            new Drink(newID(), "Nitro Cold Brew", Category.COLD_COFFEES, Money.ofDollars(6.48)),
            new Drink(newID(), "Vanilla Sweet Cream Cold Brew", Category.COLD_COFFEES, Money.ofDollars(6.48)),  // fill price
            new Drink(newID(), "Salted Caramel Cream Cold Brew", Category.COLD_COFFEES, Money.ofDollars(6.48)),
            new Drink(newID(), "Chocolate Cream Cold Brew", Category.COLD_COFFEES, Money.ofDollars(6.48)),

            // Refreshers
            new Drink(newID(), "Mango Dragonfruit Lemonade Refresher", Category.REFRESHERS, Money.ofDollars(6.48)),
            new Drink(newID(), "Strawberry Açaí Lemonade Refresher", Category.REFRESHERS, Money.ofDollars(6.48)),
            new Drink(newID(), "Pink Drink", Category.REFRESHERS, Money.ofDollars(6.48)),
            new Drink(newID(), "Dragon Drink", Category.REFRESHERS, Money.ofDollars(6.48)),
            new Drink(newID(), "Frozen Strawberry Açaí Lemonade Refresher", Category.REFRESHERS, Money.ofDollars(7.02)),
            new Drink(newID(), "Frozen Mango Dragonfruit Lemonade Refresher", Category.REFRESHERS, Money.ofDollars(7.02)),

            // Iced Teas and Lemonade
            new Drink(newID(), "Iced Black Tea", Category.ICED_TEA_AND_LEMONADE, Money.ofDollars(4.84)),
            new Drink(newID(), "Iced Black Tea Lemonade", Category.ICED_TEA_AND_LEMONADE, Money.ofDollars(5.39)),
            new Drink(newID(), "Iced Peach Green Tea", Category.ICED_TEA_AND_LEMONADE, Money.ofDollars(5.39)),
            new Drink(newID(), "Iced Peach Green Tea Lemonade", Category.ICED_TEA_AND_LEMONADE, Money.ofDollars(5.93)),
            new Drink(newID(), "Iced Green Tea", Category.ICED_TEA_AND_LEMONADE, Money.ofDollars(4.84)),
            new Drink(newID(), "Iced Green Tea Lemonade", Category.ICED_TEA_AND_LEMONADE, Money.ofDollars(5.39)),
            new Drink(newID(), "Iced Matcha Lemonade", Category.ICED_TEA_AND_LEMONADE, Money.ofDollars(5.39)),
            new Drink(newID(), "Iced Passion Tango Tea", Category.ICED_TEA_AND_LEMONADE, Money.ofDollars(4.84)),
            new Drink(newID(), "Iced Passion Tango Tea Lemonade", Category.ICED_TEA_AND_LEMONADE, Money.ofDollars(5.39)),

            // Frappuchinos
            // Coffee Frappuccinos
            new Drink(newID(), "Pistachio Frappuccino® Blended Beverage", Category.FRAPPUCHINO, Money.ofDollars(7.35)),
            new Drink(newID(), "Caramel Brulée Frappuccino® Blended Beverage", Category.FRAPPUCHINO, Money.ofDollars(7.35)),
            new Drink(newID(), "Peppermint Mocha Frappuccino® Blended Beverage", Category.FRAPPUCHINO, Money.ofDollars(7.35)),
            new Drink(newID(), "Peppermint White Chocolate Mocha Frappuccino® Blended Beverage", Category.FRAPPUCHINO, Money.ofDollars(7.35)),
            new Drink(newID(), "Mocha Cookie Crumble Frappuccino® Blended Beverage", Category.FRAPPUCHINO, Money.ofDollars(7.35)),
            new Drink(newID(), "Caramel Ribbon Crunch Frappuccino® Blended Beverage", Category.FRAPPUCHINO, Money.ofDollars(7.35)),
            new Drink(newID(), "Espresso Frappuccino® Blended Beverage", Category.FRAPPUCHINO, Money.ofDollars(8.17)),
            new Drink(newID(), "Coffee Frappuccino® Blended Beverage", Category.FRAPPUCHINO, Money.ofDollars(6.80)),
            new Drink(newID(), "Caffè Vanilla Frappuccino® Blended Beverage", Category.FRAPPUCHINO, Money.ofDollars(7.02)),
            new Drink(newID(), "Caramel Frappuccino® Blended Beverage", Category.FRAPPUCHINO, Money.ofDollars(7.02)),
            new Drink(newID(), "Mocha Frappuccino® Blended Beverage", Category.FRAPPUCHINO, Money.ofDollars(7.02)),
            new Drink(newID(), "Java Chip Frappuccino® Blended Beverage", Category.FRAPPUCHINO, Money.ofDollars(7.02)),
            new Drink(newID(), "White Chocolate Mocha Frappuccino® Blended Beverage", Category.FRAPPUCHINO, Money.ofDollars(7.02)),

            // Crème Frappuccinos (non-coffee)
            new Drink(newID(), "Pistachio Crème Frappuccino® Blended Beverage", Category.FRAPPUCHINO, Money.ofDollars(7.35)),
            new Drink(newID(), "Caramel Brulée Crème Frappuccino® Blended Beverage", Category.FRAPPUCHINO, Money.ofDollars(7.35)),
            new Drink(newID(), "Peppermint Mocha Crème Frappuccino® Blended Beverage", Category.FRAPPUCHINO, Money.ofDollars(7.35)),
            new Drink(newID(), "Peppermint White Chocolate Crème Frappuccino® Blended Beverage", Category.FRAPPUCHINO, Money.ofDollars(7.35)),
            new Drink(newID(), "Chocolate Cookie Crumble Crème Frappuccino", Category.FRAPPUCHINO, Money.ofDollars(7.35)),
            new Drink(newID(), "Caramel Ribbon Crunch Crème Frappuccino® Blended Beverage", Category.FRAPPUCHINO, Money.ofDollars(7.35)),
            new Drink(newID(), "Strawberry Crème Frappuccino® Blended Beverage", Category.FRAPPUCHINO, Money.ofDollars(7.02)),
            new Drink(newID(), "Chai Crème Frappuccino", Category.FRAPPUCHINO, Money.ofDollars(7.02)),
            new Drink(newID(), "Double Chocolaty Chip Crème Frappuccino® Blended Beverage", Category.FRAPPUCHINO, Money.ofDollars(7.02)),
            new Drink(newID(), "Matcha Crème Frappuccino® Blended Beverage", Category.FRAPPUCHINO, Money.ofDollars(7.02)),
            new Drink(newID(), "Vanilla Bean Crème Frappuccino® Blended Beverage", Category.FRAPPUCHINO, Money.ofDollars(6.80)),
            new Drink(newID(), "White Chocolate Crème Frappuccino® Blended Beverage", Category.FRAPPUCHINO, Money.ofDollars(7.02)),

            // Hot Teas
            // Tea Lattes / Specialty Hot Teas
            new Drink(IdGenerator.newID(), "Gingerbread Oatmilk Chai", Category.HOT_TEAS, Money.ofDollars(7.35)),
            new Drink(IdGenerator.newID(), "Chai Latte", Category.HOT_TEAS, Money.ofDollars(6.48)),
            new Drink(IdGenerator.newID(), "London Fog Latte", Category.HOT_TEAS, Money.ofDollars(6.48)),
            new Drink(IdGenerator.newID(), "Royal English Breakfast Latte", Category.HOT_TEAS, Money.ofDollars(6.48)),
            new Drink(IdGenerator.newID(), "Matcha Latte", Category.HOT_TEAS, Money.ofDollars(6.48)),

            // Brewed / standard Hot Teas
            new Drink(newID(), "Chai Tea", Category.HOT_TEAS, Money.ofDollars(4.63)),
            new Drink(newID(), "Earl Grey Tea", Category.HOT_TEAS, Money.ofDollars(4.63)),
            new Drink(newID(), "Royal English Breakfast Tea", Category.HOT_TEAS, Money.ofDollars(4.63)),
            new Drink(newID(), "Emperor’s Clouds & Mist® Tea", Category.HOT_TEAS, Money.ofDollars(4.63)),
            new Drink(newID(), "Mint Majesty® Tea", Category.HOT_TEAS, Money.ofDollars(4.63)),
            new Drink(newID(), "Honey Citrus Mint Tea", Category.HOT_TEAS, Money.ofDollars(4.63)),

            // Bottled Drinks
            new Drink(newID(), "Spindrift Lemon Sparkling Water", Category.BOTTLED_BEVERAGES, Money.ofDollars(3.26)),
            new Drink(newID(), "Spindrift Raspberry Lime Sparkling Water", Category.BOTTLED_BEVERAGES, Money.ofDollars(3.26)),
            new Drink(newID(), "Ethos Bottled Water", Category.BOTTLED_BEVERAGES, Money.ofDollars(3.04)),
            new Drink(newID(), "Koia Cacao Bean Protein Shake", Category.BOTTLED_BEVERAGES, Money.ofDollars(5.45)),
            new Drink(newID(), "Koia Vanilla Bean Protein Shake", Category.BOTTLED_BEVERAGES, Money.ofDollars(5.45)),
            new Drink(newID(), "Horizon Organic Lowfat Chocolate Milk", Category.BOTTLED_BEVERAGES, Money.ofDollars(3.45)),
            new Drink(newID(), "Evolution Fresh Pure Orange", Category.BOTTLED_BEVERAGES, Money.ofDollars(4.67)),
            new Drink(newID(), "Evolution Fresh Organic Defense Up", Category.BOTTLED_BEVERAGES, Money.ofDollars(5.72)),
            new Drink(newID(), "Evolution Fresh Organic Super Fruit Greens", Category.BOTTLED_BEVERAGES, Money.ofDollars(5.72)),
            new Drink(newID(), "Tree Top Organic Apple Juice", Category.BOTTLED_BEVERAGES, Money.ofDollars(3.10)),
            new Drink(newID(), "Olipop Classic Root Beer", Category.BOTTLED_BEVERAGES, Money.ofDollars(3.92)),
            new Drink(newID(), "Olipop Classic Grape", Category.BOTTLED_BEVERAGES, Money.ofDollars(3.92)),
            new Drink(newID(), "Starbucks Tripleshot® Energy Rich Vanilla", Category.BOTTLED_BEVERAGES, Money.ofDollars(5.17)),

            // Bakery Items
            new Food(newID(), "Vanilla Bean Custard Danish", Category.BAKERY, Money.ofDollars(4.84)),
            new Food(newID(), "Turkey Sage Danish", Category.BAKERY, Money.ofDollars(5.72)),
            new Food(newID(), "Baked Apple Croissant", Category.BAKERY, Money.ofDollars(5.06)),
            new Food(newID(), "Ham & Swiss Croissant", Category.BAKERY, Money.ofDollars(5.72)),
            new Food(newID(), "Butter Croissant", Category.BAKERY, Money.ofDollars(4.63)),
            new Food(newID(), "Chocolate Croissant", Category.BAKERY, Money.ofDollars(5.06)),
            new Food(newID(), "Cheese Danish", Category.BAKERY, Money.ofDollars(4.63)),
            // Loaves & Cakes
            new Food(newID(), "Banana, Walnut & Pecan Loaf", Category.BAKERY, Money.ofDollars(4.95)),
            new Food(newID(), "Iced Lemon Loaf", Category.BAKERY, Money.ofDollars(4.95)),
            new Food(newID(), "Pumpkin & Pepita Loaf", Category.BAKERY, Money.ofDollars(4.95)),
            new Food(newID(), "Cinnamon Coffee Cake", Category.BAKERY, Money.ofDollars(4.84)),
            // Muffins, Scones & Doughnuts
            new Food(newID(), "Blueberry Streusel Muffin", Category.BAKERY, Money.ofDollars(4.63)),
            new Food(newID(), "Petite Vanilla Bean Scone", Category.BAKERY, Money.ofDollars(2.65)),
            new Food(newID(), "Blueberry Scone", Category.BAKERY, Money.ofDollars(4.15)),
            new Food(newID(), "Glazed Doughnut", Category.BAKERY, Money.ofDollars(3.95)),
            // Bagels
            new Food(newID(), "Plain Bagel", Category.BAKERY, Money.ofDollars(3.54)),
            new Food(newID(), "Everything Bagel", Category.BAKERY, Money.ofDollars(3.54)),

            //Snacks
            new Food(newID(), "Mid-Day Squares Peanut Butta", Category.SNACKS_SWEETS, Money.ofDollars(3.95)),
            new Food(newID(), "Mid-Day Squares Cookie Dough", Category.SNACKS_SWEETS, Money.ofDollars(3.95)),
            new Food(newID(), "KIND Nuts Cherry & Dark Chocolate Bar", Category.SNACKS_SWEETS, Money.ofDollars(2.75)),
            new Food(newID(), "KIND Peanut Butter Dark Chocolate Bar", Category.SNACKS_SWEETS, Money.ofDollars(2.75)),
            new Food(newID(), "Butter Gourmet Popcorn", Category.SNACKS_SWEETS, Money.ofDollars(2.15)),
            new Food(newID(), "Perfectly Salted Kettle Potato Chips", Category.SNACKS_SWEETS, Money.ofDollars(2.45)),
            new Food(newID(), "Squirrel™ Classic Almonds", Category.SNACKS_SWEETS, Money.ofDollars(2.95)),
            new Food(newID(), "Salted Almond Chocolate Bites", Category.SNACKS_SWEETS, Money.ofDollars(2.95)),

            // Sandwiches
            new Food(newID(), "Crispy Grilled Cheese on Sourdough", Category.LUNCH, Money.ofDollars(8.11)),
            new Food(newID(), "Ham & Swiss on Baguette", Category.LUNCH, Money.ofDollars(5.72)),      // price not listed in some entries
            new Food(newID(), "Tomato & Mozzarella on Focaccia", Category.LUNCH, Money.ofDollars(7.89)),
            new Food(newID(), "Turkey, Provolone & Pesto on Ciabatta", Category.LUNCH, Money.ofDollars(8.44)),
            new Food(newID(), "Avocado Spread", Category.LUNCH, Money.ofDollars(1.45)),

            // Pockets
            new Food(newID(), "Spicy Falafel Pocket", Category.LUNCH, Money.ofDollars(5.72)),

            // Protein Boxes
            new Food(newID(), "Eggs & Cheddar Protein Box", Category.LUNCH, Money.ofDollars(7.89)),
            new Food(newID(), "Cheese & Fruit Protein Box", Category.LUNCH, Money.ofDollars(6.77)),
            new Food(newID(), "Eggs & Gouda Protein Box", Category.LUNCH, Money.ofDollars(7.09)),
            new Food(newID(), "Cheese Trio Protein Box", Category.LUNCH, Money.ofDollars(6.77)),
            new Food(newID(), "Cheddar & Uncured Salami Protein Box", Category.LUNCH, Money.ofDollars(7.09)
            )
    );

    @Override
    public List<MenuItem> getAll() {
        return menuItems;
    }

    @Override
    public MenuItem findByID(String id) {
        return menuItems.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Item not found"));
    }

    @Override
    public Optional<MenuItem> findByName(String name) {
        return Optional.empty();
    }

}