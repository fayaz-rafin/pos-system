package org.example.possystem.domain.order;

import org.example.possystem.domain.menu.Customization;
import org.example.possystem.domain.menu.MenuItem;


import java.util.List;

public class LineItem {
    MenuItem item;
    List<Customization> customizations;
    int quantity;

    public LineItem(MenuItem item, List<Customization> customizations) {
        this.item = item;
        this.customizations = customizations;
        this.quantity = quantity;
    }

    public MenuItem getItem() {
        return item;
    }

    public Customization getCustomization(int id) {
        return customizations.get(id);
    }

    public int getQuantity() {
        return quantity;
    }


}
