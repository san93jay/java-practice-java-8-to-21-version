package com.sanjay.practice.interfaces;

public class MultipleInterfaceMainTest {
    public static void main(String[] args) {
        TestMultipleInterfaces testMultipleInterfaces=new TestMultipleInterfaces();
        testMultipleInterfaces.canBreath();
        testMultipleInterfaces.save();
        System.out.println(Snake.getName());
    }
}
