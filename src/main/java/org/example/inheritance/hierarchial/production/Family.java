package org.example.inheritance.hierarchial.production;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import java.util.ArrayList;
public class Family {
    private static final Logger log =  LoggerFactory.getLogger(Family.class);

    public static void main(String[] args){
        List<FamilyMember> famMembers = List.of(
                new Daughter("Anu", "Noodles", List.of("Gardening")),
                new Son("Shiv", "Burger"));

        for (FamilyMember fam : famMembers){
            log.info("{}", fam.introduce());
            log.info("Gender : {}", fam.getGender());
            if(fam instanceof Daughter d){
                log.info("Hobbies {}" ,d.getHobbies());
            }
        }

        // Defensive Copy
        List<String> hobbies = new ArrayList<>(List.of("Puzzle Building"));
        Daughter mira = new Daughter("Mira", "Chicken Wings", hobbies);
        hobbies.add("Sky Diving");
        log.info("Mira Hobbies: {}", mira.getHobbies());

        // equals / hashcode : same name and same class means same person
        log.info("Same Ravi {}", new Son("Ravi", "Pizza").equals(new Son("Ravi","Noodles")));

        try{
            new Son(" ","Pizza");
        } catch(IllegalArgumentException e){
            log.warn("Rejected {}", e.getMessage());
        }
    }
}
