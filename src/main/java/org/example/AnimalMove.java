package org.example;

public interface AnimalMove {
    default void move() {
        System.out.println(this.getClass().getSimpleName() + " moves. Animals can move in various ways.");
    }
}

