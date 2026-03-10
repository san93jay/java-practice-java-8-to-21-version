package com.sanjay.practice.mutlithreading.interthread;

public class ProducedTask implements Runnable{

    SharedResources sharedResources;
    ProducedTask(SharedResources sharedResources){
        this.sharedResources=sharedResources;
    }
    @Override
    public void run() {
            System.out.println("Produced Thread " + Thread.currentThread().getName());
        try{
            Thread.sleep(5000L);
        }catch (Exception e){
           // exception handle
        }
        sharedResources.addItem();
    }
}
