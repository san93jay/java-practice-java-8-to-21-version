package com.sanjay.practice.mutlithreading.interthread;

public class SharedResourceMain {
    public static void main(String[] args) {
        System.out.println("Main Thread started");
        SharedResources sharedResources=new SharedResources();
         Thread producerThread=//new Thread(new ProducedTask(sharedResources));
                 new Thread(sharedResources::addItem);
         Thread consmerThread= new Thread(new ConsumedTask(sharedResources));
         producerThread.start();
         consmerThread.start();

         System.out.println("Main thread end");
    }
}
