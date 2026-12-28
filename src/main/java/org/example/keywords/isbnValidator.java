package org.example.keywords;

public final class isbnValidator {

    private static final int ISBN_LENGTH = 13;
    private isbnValidator(){}

    public static boolean isValid(String isbn){
        if(isbn == null || isbn.length() != ISBN_LENGTH){
            return false;
        }
        for(int i = 0; i <isbn.length(); i++){
            if (!Character.isDigit((isbn.charAt(i)))){
               return false;
            }
        }
        return true;
    }
}
