package org.example.possystem.app;

import org.example.possystem.domain.menu.*;
import org.example.possystem.repo.MenuRepository;
import org.example.possystem.util.IdGenerator;
import org.example.possystem.util.Money;


import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;

public class MainApp {
    static void main(String[] args) {
        String id = IdGenerator.newID();
        Clock clock = Clock.fixed(Instant.now(), ZoneId.systemDefault());
        Drink latte = new Drink(
                id,
                "Cafe Latte",
                Category.HOT_COFFEES,
                Money.ofDollars(4.25)
        );

        System.out.println(latte);
    }

}



