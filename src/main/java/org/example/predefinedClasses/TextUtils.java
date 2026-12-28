package org.example.predefinedClasses;

import java.util.List;
import java.util.Arrays;
import java.util.Collections;
import java.util.Locale;
import java.util.stream.Collectors;

public final class TextUtils {

    private TextUtils(){}
    public static String reverseWords(String s){
        if(s== null || s.isBlank()){
            return "";
        }
        List<String> words = Arrays.asList(s.strip().split("\\s+"));
        Collections.reverse(words);
        return String.join(" ", words);
    }
    public static boolean isNumeric(String s) {
        if(s== null || s.isBlank()){
            return false;
        }
        try{
            Integer.parseInt(s.trim());
            return true;
        } catch(NumberFormatException e){
            return false;
        }
    }

    public static boolean isPalindrome(String s){
        if (s == null || s.isBlank()){
            return false;
        }
        String words = s.replaceAll("[^a-zA-Z0-9]","").toLowerCase(Locale.ROOT);
        if(words.isEmpty()) return false;
        int start = 0;
        int end = words.length() -1;
        while(start < end){
            if(words.charAt(start) != words.charAt(end)){
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

    public static long countVowels(String s){
        if(s == null || s.isBlank()){
            throw new IllegalArgumentException("String must not be null");
        }
        return s.chars()
                .filter(c-> "aeiou".indexOf(Character.toLowerCase(c)) !=-1)
                .count();
    }

    public static String capitalize(String s){
        if(s == null || s.isBlank()){
            throw new IllegalArgumentException("String must not be null");
        }
        String result = Arrays.stream(s.strip().split("\\s+"))
                .map(word ->Character.toUpperCase(word.charAt(0)) + word.substring(1).toLowerCase())
                .collect(Collectors.joining(" "));
        return result;
    }

    public static void main(String[] args){
        System.out.println(reverseWords("hello big world"));
        System.out.println(reverseWords("a b"));
        System.out.println(isNumeric(""));
        System.out.println(isNumeric(" "));
        System.out.println(isNumeric("12a"));
        System.out.println(isNumeric("99999999999"));
        System.out.println(isPalindrome("A man, a plan, a canal: Panama"));
        System.out.println(isPalindrome("121"));
        System.out.println(capitalize("prIYA sharma"));
        System.out.println(countVowels("Ilya Rosanov"));
    }
}
