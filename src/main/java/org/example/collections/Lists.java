package org.example.collections;

import java.util.ConcurrentModificationException;
import java.util.List;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Collections;
public class Lists {
    //---- Lists - Ordered, Index Access AND Duplicates Allowed
    static void lists(){
        System.out.println("== LIST ==");
        List<String> names = new ArrayList<>();
        names.add("Priya");
        names.add("Rupa");
        names.add(0,"Vysh");
        names.add("Rupa");
        System.out.println(names);
        names.set(0,"Zeena");
        names.remove("Rupa");
        names.remove(1);
        System.out.println(names);
        System.out.println("Collection size: "+names.size());
        Collections.sort(names);
        System.out.println(names);

        System.out.println("*********************");
        List<Integer> num = new ArrayList<>(List.of(10,20,30));
        num.remove(1);
        num.remove(Integer.valueOf(10));
        System.out.println("num: "+num);

        System.out.println("*********************");
        List<String> characters = List.of("a","b");
        try{
            characters.add("c");
        } catch(Exception e){
            System.out.println("characters list is of Fixed size, immutable");
        }
        System.out.println(characters);

        System.out.println("*********************");
        List<String> chars = new ArrayList<>(List.of("a","b"));
        chars.add("c");
        System.out.println(chars);

        System.out.println("*********************");
        List<String> character = new LinkedList<>(List.of("x","y"));
        character.add("z");
        System.out.println(character);

        System.out.println("*********************");
        List<Integer> nums = new ArrayList<>(List.of(1,2,3,4,5));
        try{
            for(int n : nums){
                if(n==2){
                    nums.remove(n);
                }
            }
        } catch (ConcurrentModificationException e){
            System.out.println("Concurrent Modification Exception");
        }
        nums.removeIf(n-> n%2==0);
        System.out.println(nums);
        System.out.println("*********************");


    }
    public static void main(String[] args){
        lists();
    }
}
