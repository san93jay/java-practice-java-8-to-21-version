package com.sanjay.practice.basic;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ImmutableClassExampleMain {
    public static void main(String[] args) {
        List<String> userList=new ArrayList<>();
        userList.add("Pankaj");
        userList.add("Uma");

        Map<String , String> mapCheck=new HashMap<>();
        mapCheck.put("age", "32");
        mapCheck.put("height", "5.6");


        ImmutableClassExample immutableClassExample=new ImmutableClassExample("Sanjay", userList, mapCheck);
        immutableClassExample.getUserList().add("Atharva");
        immutableClassExample.getMapCheck().put("length", "123");
        System.out.println(immutableClassExample.getUserList());
        System.out.println(immutableClassExample.getMapCheck());
        System.out.println(immutableClassExample.getName());




    }
}
