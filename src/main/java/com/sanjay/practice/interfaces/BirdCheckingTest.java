package com.sanjay.practice.interfaces;

public interface BirdCheckingTest extends  Bird{

    void show();
    default boolean canBreath() {
        return Bird.super.canBreath();
    }
}
