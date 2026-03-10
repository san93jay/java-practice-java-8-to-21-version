package com.sanjay.practice.interfaces;

public class BirdTesting implements  Bird, LivingThings{
    @Override
    public boolean canBreath() {
        return Bird.super.canBreath();
    }

    @Override
    public void show() {

    }
}
