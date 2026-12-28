package org.example.abstraction.production;

import java.util.Objects;
public abstract class Computer {

    private final String modelName;
    private final String serialNumber;

    protected Computer(String modelName, String serialNumber){
        this.modelName = requireText(modelName, "Model Name");
        this.serialNumber = requireText(serialNumber, "Serial Number");
    }

    private static String requireText(String value, String field){
        Objects.requireNonNull(value, field+ " must not be null");
        if(value.isBlank()){
            throw new IllegalArgumentException(field+ " must not be blank");
        }

        return value;
    }

    public String getModelName(){ return modelName;}
    public String getSerialNumber() { return serialNumber;}
    public abstract void turnOn();
    public abstract void turnOff();
}
