package com.sanjay.practice.basic.singletonCheck;

public class SingletonClassLazyLoadingWithLockingExample {
    private static SingletonClassLazyLoadingWithLockingExample singletonClassLazyLoadingWithLockingExample;
    private SingletonClassLazyLoadingWithLockingExample(){
        System.out.println("Lazy loading ......");
    }

    private synchronized static SingletonClassLazyLoadingWithLockingExample getInstance(){
        if(singletonClassLazyLoadingWithLockingExample==null){
            singletonClassLazyLoadingWithLockingExample=new SingletonClassLazyLoadingWithLockingExample();
        }
        return singletonClassLazyLoadingWithLockingExample;
    }





}
