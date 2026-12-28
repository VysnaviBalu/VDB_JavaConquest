package org.example.keywords;

import org.example.exceptionHandling.production.*;

public class LibraryApp {

        public static void tryBorrow(LibraryService service, String memberID, String isbn){
            try{
                service.borrow(memberID,isbn);
                System.out.println(memberID+ " borrowed "+isbn);
            } catch(BookNotFoundException | BorrowLimitExceededException | BookAlreadyBorrowedException e){
                System.out.println(e.getMessage());
            }
        }
        public static void main(String[] args){
            System.out.println("Before using Config");
            System.out.println(LibraryConfig.LIBRARY_NAME);
            System.out.println(LibraryConfig.MAX_BORROW_DAYS);

            LibraryService service = new LibraryService();
            service.addBook(Book.of("Clean Code", "9780132350884"));
            service.addBook(Book.of("Effective Java", "9780134685991"));
            tryBorrow(service,"M2","9780132350884");
            tryBorrow(service,"M1","9780134685991");
            tryBorrow(service,"M1","0000000000000");
            tryBorrow(service,"M1","9780134685991");
            tryBorrow(service,"M1","9780132350884");
            try{
                Loan loan = service.borrow("M3", "9780132350884");
            } catch (BookNotFoundException | BookAlreadyBorrowedException e){
                System.out.println(e.getMessage());
            }
        }
}
