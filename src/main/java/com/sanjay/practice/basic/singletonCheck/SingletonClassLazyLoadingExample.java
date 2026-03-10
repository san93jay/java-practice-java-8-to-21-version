package com.sanjay.practice.basic.singletonCheck;

public class SingletonClassLazyLoadingExample {
    private static SingletonClassLazyLoadingExample singletonClassLazyLoadingExample;
    private SingletonClassLazyLoadingExample(){
        System.out.println("Lazy loading ......");
    }

    private static SingletonClassLazyLoadingExample getInstance(){
        if(singletonClassLazyLoadingExample==null){
            singletonClassLazyLoadingExample=new SingletonClassLazyLoadingExample();
        }
        return singletonClassLazyLoadingExample;
    }





}
