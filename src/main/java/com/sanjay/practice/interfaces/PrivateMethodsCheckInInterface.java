package com.sanjay.practice.interfaces;

public interface PrivateMethodsCheckInInterface {
    default void performance(){
        initConnection();
        System.out.println("Connection Initiated");
    }

    private  void initConnection(){
        System.out.println("Connection started");
    }
}
