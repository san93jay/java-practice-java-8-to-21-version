package com.sanjay.practice.interfaces;

public interface Bird {
    default boolean canBreath(){
        return true;
    }
    void show();
}
