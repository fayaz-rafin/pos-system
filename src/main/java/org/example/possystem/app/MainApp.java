package org.example.possystem.app;

import org.example.possystem.util.IdGenerator;
import org.example.possystem.util.Money;

public class MainApp {
    static void main(String[] args) {
        Money latte = Money.ofDollars(5.25);;
        String id = IdGenerator.newID();
        System.out.println("Latte: "+ latte + "\n ID: "+ id);
    }

}

