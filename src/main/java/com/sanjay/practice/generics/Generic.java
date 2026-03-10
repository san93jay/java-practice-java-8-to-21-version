package com.sanjay.practice.generics;

public class Generic<T> {
    T value;
    public Generic(T value){
        this.value=value;
    }

    public  T getValue(){
        return  value;
    }
}
