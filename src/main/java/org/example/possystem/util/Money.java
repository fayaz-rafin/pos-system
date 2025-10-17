package org.example.possystem.util;

public final class Money {
    long cents;
    double dollars;
    public Money(long cents) {
        this.cents = cents;
    }
    static Money ofCents(long cents) {
        return new Money(cents);
    }
    public static Money ofDollars(double dollars) {
        return new Money(Math.round(dollars * 100));
    }

    public Money plus(Money other) {
        return new Money(cents + other.cents);
    }
    public Money minus(Money other) {
        return new Money(cents - other.cents);
    }
    public Money times(int multiplier) {
        return new Money(cents * multiplier);
    }
    public long toCents() {
        return cents;
    }
    public double toDollars() {
        return this.cents/100.0;
    }
    @Override
    public String toString(){
        double dollars = this.cents/100.0;
        return String.format("%.2f", dollars);
    }

    public int compareTo(Money other){
        return Long.compare(this.cents, other.cents);
    }



}
