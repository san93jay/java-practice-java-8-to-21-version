package com.sanjay.practice.mutlithreading.basic;
// Thread class Implements Runnable Interface
// Thread have-
//init()
// run()
//sleep()
//start()
//stop()
//interrupt()


public class ThreadCreationByRunnable implements Runnable{
    @Override
    public void run() {
        System.out.println("Under Thread Creation Thread id :-  "+ Thread.currentThread().threadId() +" Thread name :- "+ Thread.currentThread().getName());
    }
}
