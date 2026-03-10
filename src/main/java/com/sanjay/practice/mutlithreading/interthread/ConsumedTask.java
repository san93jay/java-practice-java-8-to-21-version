package com.sanjay.practice.mutlithreading.interthread;

public class ConsumedTask implements Runnable{
    SharedResources sharedResources;
    ConsumedTask(SharedResources sharedResources){
        this.sharedResources=sharedResources;
    }
    @Override
    public void run() {
        System.out.println("Consume Thread " + Thread.currentThread().getName());
        try{
            sharedResources.consumedItem();
        }catch (Exception e){
            // consume exception handle
        }
    }
}
