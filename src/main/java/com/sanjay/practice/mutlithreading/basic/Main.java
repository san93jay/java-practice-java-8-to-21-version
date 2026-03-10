package com.sanjay.practice.mutlithreading.basic;

public class Main {
    public static void main(String[] args) {
       // First by Runnable Interface
        System.out.println("Going inside main method :-" + Thread.currentThread().getName());
        ThreadCreationByRunnable threadCreationByRunnable=new ThreadCreationByRunnable();
        Thread thread=new Thread(threadCreationByRunnable);
        thread.start();
        System.out.println("Finished main method :-" + Thread.currentThread().getName());

        // Second extending Thread class

        System.out.println("Going inside main method for Thread class:-" + Thread.currentThread().getName());
        ThreadCreationByExtendingThreadClass threadCreationByThread=new ThreadCreationByExtendingThreadClass();
        threadCreationByThread.start();
        System.out.println("Finished main method for Thread class:-" + Thread.currentThread().getName());


    }
}
