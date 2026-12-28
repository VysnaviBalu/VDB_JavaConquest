package org.example.keywords;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.Objects;

public class Book {
    private static final AtomicInteger ID_Generated = new AtomicInteger();
    // Each book is unique
    private final int id;
    private final String title;
    private final String isbn;
    


    private Book(String title, String isbn){
        Objects.requireNonNull(title, "Title must not be null");
        if(title.isBlank()){
            throw new IllegalArgumentException("Title should not be null");
        }
        if(!isbnValidator.isValid(isbn)){
            throw new IllegalArgumentException("ISBN must be 13 digits");
        }

        this.id = ID_Generated.incrementAndGet();
        this.title = title;
        this.isbn = isbn;
    }

    public static Book of(String title, String isbn){
        return new Book(title, isbn);
    }

    public static int getTotalBooksCreated(){
        return ID_Generated.get();
    }


    @Override
    public String toString(){
        return "Book[id = "+id+" , title = "+title+ " , ISBN = "+isbn+ "]";
    }

    public String getISBN() {
        return isbn;
    }
    public String getTitle() {return title;}
}
