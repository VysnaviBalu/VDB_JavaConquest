package org.example.exceptionHandling.production;

public class BookAlreadyBorrowedException extends Exception{
    public BookAlreadyBorrowedException(String message){
        super(message);
    }
}
