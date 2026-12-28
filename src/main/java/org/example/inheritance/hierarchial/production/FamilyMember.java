package org.example.inheritance.hierarchial.production;

import java.util.Objects;
public abstract class FamilyMember {
     private final String name;
     private final String gender;
     private final String favouriteFood;

     // protected : only subclasses can call this, so base class cannot be created alone
     protected FamilyMember(String name, String gender, String favouriteFood){
         this.name = requireText(name, "name");
         this.gender = Objects.requireNonNull(gender, "Gender must not be null");
         this.favouriteFood = requireText(favouriteFood, "Favourite Food");
     }

     protected static String requireText(String value, String field){
         if(value == null || value.isBlank()){
             throw new IllegalArgumentException(field+ " value cannot be null");
         }
         return value.trim();
     }

     // Getters
     public String getName(){ return name; }
     public String getGender() { return gender; }
     public String getFavouriteFood() { return favouriteFood; }

     public abstract String introduce();

     // Identity is the name .getClass() keeps equals symmetric across all subclasses
    @Override
    public final boolean equals(Object o){
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        return name.equals(((FamilyMember)o).name);
    }

    @Override
    public int hashCode(){ return Objects.hashCode(name);}

}
