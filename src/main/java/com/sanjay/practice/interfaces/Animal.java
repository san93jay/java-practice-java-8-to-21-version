package com.sanjay.practice.interfaces;

public interface Animal {
    void canBreath();
    default void save(){
        System.out.println("this is animal interface");
    }
    static String getName(){
        return "Animal";
    }

    private void getType(){
        System.out.println("this is private Animal interface method");
    }
}
