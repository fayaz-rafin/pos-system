package org.example.possystem.domain.menu;

import org.example.possystem.util.Money;

public class Customization {
    private final CustomizationType type;
    private final Money price ;
    private final String option;

    public Customization(CustomizationType type, String option, Money price) {

        if (type == null) throw new IllegalArgumentException("Customization type cannot be null");
        if (option == null || option.isBlank()) throw new IllegalArgumentException("Option cannot be blank");
        if (price == null) throw new IllegalArgumentException("Price cannot be null");
        if (price.toCents() < 0) throw new IllegalArgumentException("Price cannot be negative");

        this.type = type;
        this.option = option;
        this.price = price;

    }

    public CustomizationType getType() {
        return type;
    }
    public Money getPrice() {
        return price;
    }
    public String getOption() {
        return option;
    }


}
