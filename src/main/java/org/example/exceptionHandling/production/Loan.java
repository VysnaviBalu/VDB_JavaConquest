package org.example.exceptionHandling.production;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import java.util.Objects;

public record Loan(String isbn, String memberId, LocalDate dueDate) {

    private static final BigDecimal FINE_PER_DAY = new BigDecimal("2.00");
    private static final DateTimeFormatter DUE_FORMAT = DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH);

    public Loan{
        Objects.requireNonNull(isbn, "ISBN must not be null");
        Objects.requireNonNull(memberId, "MemberId must not be null");
        Objects.requireNonNull(dueDate, "DueDate must not be null");
    }

    public BigDecimal fine(LocalDate returnedOn){
        Objects.requireNonNull(returnedOn, "returnedOn must not be null");
        long daysLate = ChronoUnit.DAYS.between(dueDate,returnedOn);
        if(daysLate <=0){
            return BigDecimal.ZERO;
        }
        return FINE_PER_DAY.multiply(BigDecimal.valueOf(daysLate));
    }

    public String formattedDueDate(){
        return dueDate.format(DUE_FORMAT);
    }
}