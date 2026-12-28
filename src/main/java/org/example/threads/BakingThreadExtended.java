package org.example.threads;

public class BakingThreadExtended {
    public static void main(String[] args){
        int cakeCount = 2;
        for(int i = 0; i < cakeCount; i++){
            ThreadExtended cake = new ThreadExtended();
            cake.setName("Cake: "+(i+1));
            cake.start();
            try{
                cake.sleep(2000);
            } catch(InterruptedException e){
                System.out.println(e.getMessage());
            }
        }

        for(int i =0; i < cakeCount; i++){
            ThreadInterface cake = new ThreadInterface();
            Thread thread = new Thread(cake);
            thread.start();
        }

        ThreadExtended sample = new ThreadExtended();
        sample.start();
        System.out.println(sample.isAlive());
        try {
            sample.join();
        } catch (InterruptedException e){
            System.out.println(e.getMessage());
        }



        System.out.println("Nearing the End");
        System.out.println(sample.isAlive());
    }
}
