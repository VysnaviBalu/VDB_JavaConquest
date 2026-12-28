package org.example.strings;

public class StringsExample {
    static void strings(){
        String s = "abd";
        System.out.println(s);
        s = s + "xyz";
        System.out.println(s);

        String s1 = "pqr";
        String s2 = "pqr";
        String s3 = new String("PQR");

        if(s1 == s2){
            System.out.println("s1 == s2");
        } else {
            System.out.println("s1 != s2");
        }

        if(s1 == s3){
            System.out.println("s1 == s3");
        } else if (s1.equals(s3)){
            System.out.println("s1.equals(s3)");
        } else if (s1.equalsIgnoreCase(s3)){
            System.out.println("s1.equalsIgnoreCase(s3)");
        }

        StringBuilder sb = new StringBuilder("This is first line ");
        sb.append("This is second line ");
        sb.append("This is third line ");
        String str = sb.toString();
        System.out.println(str);
    }

    public static void main(String[] args){
        strings();
    }
}
