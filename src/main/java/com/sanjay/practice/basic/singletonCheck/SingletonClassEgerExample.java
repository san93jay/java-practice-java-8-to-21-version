package com.sanjay.practice.basic.singletonCheck;

public class SingletonClassEgerExample {
    private static SingletonClassEgerExample singletonClassEgerExample=new SingletonClassEgerExample();
    private SingletonClassEgerExample(){
        System.out.println("Singlton class eger loading");
    }
    public static SingletonClassEgerExample getInstance(){
        return singletonClassEgerExample;
    }
}
