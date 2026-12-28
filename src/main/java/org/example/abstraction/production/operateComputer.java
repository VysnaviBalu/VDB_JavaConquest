package org.example.abstraction.production;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

import java.math.BigDecimal;
import java.util.List;

public class operateComputer {

    public static void main(String[] args){
        final Logger log = LoggerFactory.getLogger(operateComputer.class);

        List<Computer> computer = List.of(new Dell("Dell Premium", "DellPRE12345", new BigDecimal("120000.00")),
                new Dell("Dell S", "DellS12345", new BigDecimal("136000.89")),
                new Dell("Alienware","DellAli12345",new BigDecimal("167000.67")),
                new HP("HP Elite Desk", "HPELI12345"),
                new HP("HP PRO SERIES","HPPro12345"));

        for ( Computer comp : computer){
           log.info("Model {} with Serial Number {}", comp.getModelName(), comp.getSerialNumber());
            if(comp instanceof  Dell d){
                log.info("Costs {} ",d.getPrice());
            }
            comp.turnOn();
            comp.turnOff();
        }

    }

}
