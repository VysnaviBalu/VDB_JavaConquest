package org.example.keywords;

public final class LibraryConfig {
    public static final String LIBRARY_NAME;
    public static final int MAX_BORROW_DAYS;

    static{
        LIBRARY_NAME = "City Central Library";
        MAX_BORROW_DAYS = 14;
        System.out.println("LibraryConfig Loaded");
    }

    private LibraryConfig(){};
}
