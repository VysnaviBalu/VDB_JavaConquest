package org.example.inheritance.hierarchial.production;

import java.util.List;
public class Daughter extends FamilyMember {
    private final List<String> hobbies;

    public Daughter(String name, String favouriteFood, List<String> hobbies){
        super(name, String.valueOf(Gender.FEMALE), favouriteFood);
        if(hobbies == null || hobbies.isEmpty()){
            throw new IllegalArgumentException("hobbies must not be empty");
        }
        // Defensive copy: toList() makes an unmodifiable list so, the callers list cant change ours

        this.hobbies = hobbies.stream()
                .map(h -> requireText(h, "hobbies"))
                .toList();
    }

    // Already unmodifiable, so it can be hand out directly
    public List<String> getHobbies(){ return hobbies; }
    @Override
    public String introduce(){
        return "Daughter: "+getName()+ " loves "+getFavouriteFood();
    }

}
