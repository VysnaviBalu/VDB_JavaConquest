package org.example.scanner;

import java.math.BigDecimal;
import java.util.Locale;
import java.util.Scanner;
import java.util.NoSuchElementException;
import java.util.List;
import java.util.ArrayList;

public class ExpenseTracker {
  record Expense(String description, BigDecimal amount){};


    static Expense parseExpense(String line){
        if(line == null || line.isBlank()){
            throw new IllegalArgumentException("Expense input should not be null");
        }
        try (Scanner row = new Scanner(line).useDelimiter(",").useLocale(Locale.US)){
            String description = row.next();
            if(!row.hasNextBigDecimal()){
                throw new IllegalArgumentException("Amount missing or not a number "+line);
            }
            BigDecimal amount = row.nextBigDecimal();
            if(amount.signum() <= 0){
                throw new IllegalArgumentException("Amount must be positive");
            }
            return new Expense(description, amount);

        } catch (NoSuchElementException e){
            throw new IllegalArgumentException("Expected: Description, amount "+e.getMessage());
        }
    }
    static BigDecimal total(List<Expense> expenses){
        return expenses.stream()
                .map(Expense::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       List<Expense> expenses = new ArrayList<>();

       while(true){
           System.out.println("1)Add 2)List 3)Total 4)Quit");
           String option = sc.nextLine().trim();
           switch(option){
               case "1"-> {System.out.println("Enter Description, amount");
               try{
                   expenses.add(parseExpense(sc.nextLine()));
               }catch(IllegalArgumentException e){
                   System.out.println("Invalid Argument "+e.getMessage());
               }}
               case "2"-> expenses.forEach(System.out::println);
               case "3"-> System.out.println("Total: "+total(expenses));
               case "4" ->{return;}
               default -> System.out.println("Enter 1 to 4");
           }
       }
    }
}
