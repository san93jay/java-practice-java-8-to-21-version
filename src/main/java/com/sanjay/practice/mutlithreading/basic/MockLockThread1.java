package com.sanjay.practice.mutlithreading.basic;

public class MockLockThread1 implements Runnable {
    MockLockExample obj;
    MockLockThread1(MockLockExample obj){
        this.obj=obj;
    }

    @Override
    public void run() {
          obj.task1();
    }
}
