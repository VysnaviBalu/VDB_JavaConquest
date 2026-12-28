package org.example.threads;

public class ThreadInterface implements Runnable{
    @Override
    public void run() {
        System.out.println("Mixing Ingredients for the Runnable Cake: "+Thread.currentThread().getId());
        System.out.println("Baking the Runnable Cake: "+Thread.currentThread().getId());
        System.out.println("Decorating Runnable the Cake: "+Thread.currentThread().getId());
    }
}
