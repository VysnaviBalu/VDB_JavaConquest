package org.example.inheritance.hierarchial.production;

public class Son extends FamilyMember {

    public Son(String name, String favouriteFood){
        super(name, String.valueOf(Gender.MALE), favouriteFood);
    }

    @Override
    public String introduce(){
        return "Son: " +getName()+ " loves "+getFavouriteFood();
    }
}
