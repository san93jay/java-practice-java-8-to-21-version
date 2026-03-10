package com.sanjay.practice.mutlithreading.basic;

public class ThreadCreationByExtendingThreadClass extends Thread{
    @Override
    public void run() {

        System.out.println("Under Thread Creation by Thread class Thread id :-  "+ Thread.currentThread().threadId() +" Thread name :- "+ Thread.currentThread().getName());
        super.run();
    }
}
