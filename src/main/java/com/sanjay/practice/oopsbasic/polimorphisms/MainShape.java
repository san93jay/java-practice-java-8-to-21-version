package com.sanjay.practice.oopsbasic.polimorphisms;

public class MainShape {
    public static void main(String[] args) {
        ChildShape1 childShape1=new ChildShape1();
        ParentShape parentShape=new ChildShape1();
        ParentShape parentShape1=new ChildShape2();
        childShape1.area();
        // if child class don't have shape static method then it's called parent class static method
       // so we can inherit static method but can't override static method
        childShape1.shape(); // Static member 'com.sanjay.practice.oopsbasic.polimorphisms.ChildShape1.shape()' accessed via instance reference


        parentShape.area();
        parentShape.shape(); // type casting without we can call shape method because it's not in parent class
        parentShape1.area();
    }
}
