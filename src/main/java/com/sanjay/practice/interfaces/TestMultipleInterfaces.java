package com.sanjay.practice.interfaces;

public class TestMultipleInterfaces implements Animal, Snake{
    @Override
    public void canBreath() {
        System.out.println("Animal or Snakes can breath");
    }

    @Override
    public void save() {
        //Snake.super.save(); // if we want to call snakes save default method
        Animal.super.save(); // if we want to call Animal save default method
    }
}
