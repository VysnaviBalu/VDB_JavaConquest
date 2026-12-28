package org.example.exceptionHandling.production;

import java.util.Map;
import java.util.HashMap;
import org.example.keywords.Book;
import org.example.keywords.LibraryConfig;

import java.util.Objects;
import java.time.Clock;
import java.time.LocalDate;
import java.util.Optional;
import java.math.BigDecimal;

public class LibraryService {

    private static final int MAX_BORROW = 3;
    private final Map<String, Book> catalog = new HashMap<>();
    private final Map<String, Loan> loans = new HashMap<>();
    private final Map<String,Integer> borrowCount  = new HashMap<>();
    private final Clock clock;

    public LibraryService(){
        this(Clock.systemDefaultZone());
    }

    public LibraryService(Clock clock){
        this.clock = Objects.requireNonNull(clock);
    }

    public void addBook(Book book){
        Objects.requireNonNull(book,"Book must not be null");
        catalog.put(book.getISBN(), book);
    }

    public Optional<Book> findBook(String isbn){
        return Optional.ofNullable(catalog.get(isbn));
    }

    public Loan borrow(String memberID, String isbn) throws BookNotFoundException, BookAlreadyBorrowedException {
        if(memberID == null || memberID.isBlank() || isbn == null || isbn.isBlank()){
            throw new IllegalArgumentException("MemberId or ISBN should not be null or blank");
        }
        findBook(isbn).orElseThrow(
                () -> new BookNotFoundException("No book found with ISBN: "+isbn)
        );

        Loan existing = loans.get(isbn);
        if(existing !=null){
            throw new BookAlreadyBorrowedException("ISBN "+isbn+ " already borrowed by "+existing.memberId());
        }
        if(borrowCount.getOrDefault(memberID, 0) >= MAX_BORROW ){
            throw new BorrowLimitExceededException("Member "+memberID+ " already has "+MAX_BORROW+ " books");
        }

        Loan loan = new Loan(isbn, memberID, LocalDate.now(clock).plusDays(LibraryConfig.MAX_BORROW_DAYS));
        loans.put(isbn,loan);
        borrowCount.merge(memberID,1,Integer::sum);
        return loan;
    }

    public BigDecimal returnBook(String memberID, String isbn, LocalDate returnedOn){
       Loan loan = loans.get(isbn);
       if(loan == null || !loan.memberId().equals(memberID)){
           throw new IllegalStateException ("ISBN "+isbn+ " not borrowed by "+memberID);
       }
       BigDecimal fine = loan.fine(returnedOn);
       loans.remove(isbn);
       borrowCount.merge(memberID, -1,Integer::sum);
       return fine;
    }

    public String receipt(Loan loan){
        String title = findBook(loan.isbn()).map(Book::getTitle).orElse("Unknown");
        StringBuilder sb = new StringBuilder();
        sb.append("--- Library Receipt ---\n");
        sb.append(String.format("%-8s:", "Member", loan.memberId()));
        sb.append(String.format("%-8s:", "Book", title));
        sb.append(String.format("%-8s:", "ISBN", loan.isbn()));
        sb.append(String.format("%-8s:", "Due", loan.formattedDueDate()));
        return sb.toString();
    }
}
