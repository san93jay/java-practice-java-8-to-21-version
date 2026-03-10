package com.sanjay.practice.mutlithreading.basic;

public class MainMockLocker {
    public static void main(String[] args) {
        MockLockExample mockLockExample=new MockLockExample();
       Thread thread=new Thread(mockLockExample::task1); // using Method reference
        Thread thread1=new Thread(()-> mockLockExample.task2()); // Using lambda expression
        Thread thread2=new Thread(mockLockExample::task3);
       // Thread thread3=new Thread(()->mockLockExample.task1());
       // Thread thread4=new Thread(()-> mockLockExample.task2());
        MockLockThread1 mockLockThread1=new MockLockThread1(mockLockExample);
        Thread thread5=new Thread(mockLockThread1);
        //thread.start();
        thread5.start();
        thread1.start();
        thread2.start();
        //thread3.start();
        //thread4.start();
        System.out.println("Main method done");

    }
}
