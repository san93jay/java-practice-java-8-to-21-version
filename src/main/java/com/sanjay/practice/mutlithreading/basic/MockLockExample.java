package com.sanjay.practice.mutlithreading.basic;

public class MockLockExample {
    public synchronized void task1(){

        try{
            System.out.println("Inside task1");
            Thread.sleep(10000);
            System.out.println("Task1 completed");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }

    public void task2(){
        System.out.println("Inside task2 , before Synchronized block");
        synchronized (this){
            System.out.println("Inside task2 , after Synchronized block");
        }

    }
    public void task3(){
        System.out.println("Inside task3");
    }

}
