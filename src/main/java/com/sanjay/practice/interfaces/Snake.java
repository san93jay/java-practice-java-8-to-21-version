package com.sanjay.practice.interfaces;

public interface Snake {
    void canBreath();
    default void save(){
        System.out.println("this is snakes interface");
    }

    static String getName(){
        return "Snakes";
    }

    private void getType(){
        System.out.println("this is private Snakes interface method");
    }
}
