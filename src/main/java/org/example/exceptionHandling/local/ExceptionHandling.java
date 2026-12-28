package org.example.exceptionHandling.local;

import java.util.Scanner;
public class ExceptionHandling {
    static void checkAge(int age){
        if(age <18){
            throw new IllegalArgumentException("Age must be atleast 18, got"+age);
        } else {
            System.out.println("The person is an adult");
        }
    }

    static void checkTemperature(double temp) throws ColdWeatherException,IllegalArgumentException{
        if(temp < 20.0){
            throw new ColdWeatherException("Its colder today");
        } else if (temp > 50.0) {
            throw new IllegalArgumentException("Invalid argument , temperature must be 50 at the most");
        } else {
            System.out.println("Good Weather today");
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter a number:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        try{
            System.out.println(a/b);
        }catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }finally{
            System.out.println("Finally Block");
        }

        checkAge(25);
        try{
            checkAge(17);
        }catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        try{
            checkTemperature(36.0);
        } catch(ColdWeatherException e){
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        System.out.println("End of execution");
    }
}
