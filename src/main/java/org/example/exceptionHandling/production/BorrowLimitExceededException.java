package org.example.exceptionHandling.production;

public class BorrowLimitExceededException extends RuntimeException{
    public BorrowLimitExceededException(String message){
        super(message);
    }
}
