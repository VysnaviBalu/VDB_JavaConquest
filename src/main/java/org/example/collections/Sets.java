package org.example.collections;

import java.util.Set;
import java.util.HashSet;
import java.util.List;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class Sets {
    // ---- SET : No Duplicates ----------
    static void sets(){
        System.out.println("== SET == ");
        Set<String> hash = new HashSet<>();
        System.out.println(hash.add("b")+ " "+hash.add("a")+ " "+hash.add("b"));
        System.out.println(hash);

        System.out.println("*********************");
        Set<String> linked = new LinkedHashSet<>(List.of("c","c","a","b"));
        System.out.println("LinkedHashSet: "+linked);

        System.out.println("*********************");
        Set<String> tree = new TreeSet<>(List.of("c","a","b"));
        System.out.println("TreeSet: " +tree);

        System.out.println("*********************");
        Set<Integer> s1 = new HashSet<>(List.of(1,2,3));
        Set<Integer> s2 = new HashSet<>(List.of(2,3,4));

        Set<Integer> union = new TreeSet<>(s1);
        union.addAll(s2);
        System.out.println("Union = "+union);

        Set<Integer> intersection = new TreeSet<>(s1);
        intersection.retainAll(s2);
        System.out.println("Intersection = "+intersection);

        Set<Integer> difference = new TreeSet<>(s1);
        difference.removeAll(s2);
        System.out.println("Difference = "+difference);

        System.out.println("*********************");
        List<Integer> withDupes = List.of(1,2,2,3,3,4);
        System.out.println("Dedupes = "+ new LinkedHashSet<>(withDupes));
    }

    public static void main(String[] args){
        sets();
    }
}
