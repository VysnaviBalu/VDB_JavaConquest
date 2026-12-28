package org.example.collections;

import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ArrayList;

public class Maps {
    //-------- MAP : Key -> Value -------
    static void maps(){
        System.out.println("== MAP ==");
        Map<String, Integer> marks = new HashMap<>();
        marks.put("Priya",88);
        marks.put("Arun",74);
        marks.put("Priya", 90);
        System.out.println("Priya Marks: " +marks.get("Priya"));
        System.out.println("Zed Marks: "+marks.get("Zed"));
        System.out.println("Zed Marks :"+marks.getOrDefault("Zed",0));
        marks.putIfAbsent("Kavya",91);
        marks.putIfAbsent("Arun",85);
        marks.merge("Arun",6,Integer::sum);
        for(Map.Entry<String,Integer> e : marks.entrySet()){
            System.out.println(e.getKey()+ " -> "+e.getValue());
        }
        System.out.println("Trying the TreeMap version");
        for(Map.Entry<String, Integer> e: new TreeMap<>(marks).entrySet()){
            System.out.println(e.getKey()+ " -> "+e.getValue());
        }

        System.out.println("*********************");
        Map<String, Integer> linked = new LinkedHashMap<>();
        linked.put("z",1); linked.put("a",2);
        System.out.println("Linked HashMap: "+linked);
        System.out.println("TreeMap: "+ new TreeMap<>(linked));

        System.out.println("*********************");
        Map<Character, Integer> freq = new TreeMap<>();
        for(char c : "banana".toCharArray()){
            freq.merge(c,1,Integer::sum);
        }
        System.out.println("banana = "+freq);

        System.out.println("*********************");
        Map<String, List<String>> groups = new HashMap<>();
        groups.computeIfAbsent("fruit", k-> new ArrayList<>()).add("Apple");
        groups.computeIfAbsent("fruits", k-> new ArrayList<>()).add("Mango");
        System.out.println(groups);

    }
    public static void main(String[] args){
        maps();
    }
}
