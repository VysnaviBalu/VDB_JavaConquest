package org.example.threads;

public class ThreadExtended extends Thread{
    public void run(){
        // Using Baking as an Example
        System.out.println("Mixing Ingredients for the Thread Cake: "+ThreadExtended.currentThread().getId());
        System.out.println("Baking the Thread Cake: "+ThreadExtended.currentThread().getId());
        System.out.println("Decorating Thread the Cake: "+ThreadExtended.currentThread().getId());
        System.out.println("Cake Delivered : "+ThreadExtended.currentThread().getName());
    }
}
