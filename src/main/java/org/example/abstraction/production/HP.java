package org.example.abstraction.production;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
public class HP extends Computer{


    private static final Logger log = LoggerFactory.getLogger(HP.class);

    public HP(String modelName, String serialNumber){
        super(modelName, serialNumber);
    }

    @Override
    public void turnOn(){
        log.info("Turning ON HP Computer {}",getModelName());
    }

    @Override
    public void turnOff(){
        log.info("Turning OFF HP Computer {}",getModelName());
    }
}
