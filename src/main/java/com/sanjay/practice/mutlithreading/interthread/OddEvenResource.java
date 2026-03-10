package com.sanjay.practice.mutlithreading.interthread;

public class OddEvenResource {

    boolean isOdd=false;
    private int currentNumber=1;
    private final int max;
    OddEvenResource(int max){
        this.max=max;
    }


    public synchronized void evenItem(){
            try{
                while (currentNumber<=max){
                    while(currentNumber%2!=0){
                       wait();
                    }
                }
            }catch (Exception e){
                // exception handle
            }

        if (currentNumber <= max) {
            System.out.println(Thread.currentThread().getName() + ": " + currentNumber);
            currentNumber++;
            notify(); // Notify the waiting odd thread
        }
    }

    public synchronized void oddItem(){
        while (currentNumber <= max) {
            // If the number is even, the odd thread should wait
            while (currentNumber % 2 == 0) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            if (currentNumber <= max) {
                System.out.println(Thread.currentThread().getName() + ": " + currentNumber);
                currentNumber++;
                notify(); // Notify the waiting even thread
            }
        }
    }
}
