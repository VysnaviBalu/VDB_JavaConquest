package org.example.inheritance.composition;

public class CompositionDemo {
    public static void main(String[] args){
        new Car(new PetrolEngine()).drive();
        new Car(new DieselEngine()).drive();
    }
}
