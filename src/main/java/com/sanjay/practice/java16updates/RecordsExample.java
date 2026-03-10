package com.sanjay.practice.java16updates;

import java.util.ArrayList;
import java.util.List;

// it helps to create immutable class in short way
// It's designed for reduced boiler code for data carrying classes(POJO)
// extends are not allowed
public class RecordsExample {
    public static void main(String[] args) {
        List<String> list=new ArrayList<>();
        list.addFirst("uma");
        UserRecordDetails userRecordDetails=new UserRecordDetails("sanjay", 32,list);
        UserRecordDetails.setAddress("UP");
        // I can change list or map so create a defensive copy
       // userRecordDetails.hobbies().addFirst("Atharva"); // now we will get an java.lang.UnsupportedOperationException
        System.out.println(userRecordDetails);

        UserRecordsDetailsForextendsUserInterface userRecordsDetailsForextendsUserInterface=new UserRecordsDetailsForextendsUserInterface("sanjay", 32);
        UserRecordsDetailsForextendsUserInterface userRecordsDetailsForextendsUserInterface1=new UserRecordsDetailsForextendsUserInterface("sanjay", 32);
        System.out.println(userRecordsDetailsForextendsUserInterface.equals(userRecordsDetailsForextendsUserInterface1));



    }
}
