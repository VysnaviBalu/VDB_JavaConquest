package org.example.inheritance.composition;

public class Car {
    private final Engine engine;

    Car(Engine engine){
        this.engine = engine;
    }

    void drive(){
        engine.start();
        System.out.println("Car moves");
    }
}
