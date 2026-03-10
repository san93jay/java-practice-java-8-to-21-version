package com.sanjay.practice.oopsbasic.polimorphisms;

public class ChildShape1 extends ParentShape{
    @Override
    public void area(){
        System.out.println("Child area called");
    }

    //@Override
    public static void shape(){
        System.out.println("Child one shape called");

    }
}
