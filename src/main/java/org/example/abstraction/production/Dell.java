package org.example.abstraction.production;

import java.math.BigDecimal;
import java.util.Objects;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

public class Dell extends Computer{

    private final BigDecimal price;


    private static final Logger log = LoggerFactory.getLogger(Dell.class);

    public Dell(String modelName, String serialNumber, BigDecimal price){
        super(modelName, serialNumber);
        this.price = Objects.requireNonNull(price, "Price must not be null");
        if(price.signum() < 0){
            throw new IllegalArgumentException("Price must not be negative");
        }

    }

    public BigDecimal getPrice(){ return price;}

    @Override
    public void turnOn(){
        log.info("Turning ON Dell Computer: {}",getModelName());
    }

    @Override
    public void turnOff(){
        log.info("Turning OFF Dell Computer: {}",getModelName());
    }

}
