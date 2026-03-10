package com.sanjay.practice.basic.singletonCheck;

public class SingletonClassLazyLoadingWithDoubleLockingExample {
    private static volatile SingletonClassLazyLoadingWithDoubleLockingExample singletonClassLazyLoadingWithDoubleLockingExample;
    private SingletonClassLazyLoadingWithDoubleLockingExample(){
        System.out.println("Lazy loading ......");
    }

    private static SingletonClassLazyLoadingWithDoubleLockingExample getInstance(){
        if(singletonClassLazyLoadingWithDoubleLockingExample==null){
            synchronized (SingletonClassLazyLoadingWithDoubleLockingExample.class){
                if(singletonClassLazyLoadingWithDoubleLockingExample==null){
                    singletonClassLazyLoadingWithDoubleLockingExample=new SingletonClassLazyLoadingWithDoubleLockingExample();
                }
            }
        }
        return singletonClassLazyLoadingWithDoubleLockingExample;
    }





}
