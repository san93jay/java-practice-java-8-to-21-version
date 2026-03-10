package com.sanjay.practice.mutlithreading.interthread;

public class SharedResources {
    boolean isItemAvailable=false;

    public synchronized void addItem(){
        isItemAvailable=true;
        System.out.println("Item added by "+ Thread.currentThread().getName()+ " And invoking all waiting threads!");
        notifyAll();
    }

    public synchronized void consumedItem(){
        System.out.println("Consume Item method use by" + Thread.currentThread().getName());
        while (!isItemAvailable){
            try{
                System.out.println(Thread.currentThread().getName()+ " is waiting now");
                wait();
            }catch (Exception e){
                // error handle
            }

        }
        System.out.println("Item consumed by " + Thread.currentThread().getName());
        isItemAvailable=false;
    }
}
