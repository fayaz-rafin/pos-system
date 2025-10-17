package org.example.possystem.app;

import org.example.possystem.util.IdGenerator;
import org.example.possystem.util.Money;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;

public class MainApp {
    static void main(String[] args) {
        Money latte = Money.ofDollars(5.25);;
        String id = IdGenerator.newID();
        Clock clock = Clock.fixed(Instant.now(), ZoneId.systemDefault());
        System.out.println("Latte: "+ latte + "\n ID: "+ id + "\n" + clock);

    }

}

