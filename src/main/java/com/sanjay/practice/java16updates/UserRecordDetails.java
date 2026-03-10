package com.sanjay.practice.java16updates;

import java.util.List;
// 'extends' not allowed on records
// static are allowed , as they are not belong to individuable instances
// so each user Object is still immutable
// we can create canonical constructor or compact constructor
public record UserRecordDetails(String name, int age, List<String> hobbies) implements RecordInterfaceForRecordsTest {
    private static String address;

    // canonical constructor
   /* public UserRecordDetails(String name, int age, List<String> list) {
        this.name = name;
        this.age = age;
        this.list = list;
    }*/

    // compact constructor if created then it's not allow to create canonical constructor because it's created by default internally
    // with this one we can put our logic
   /* public UserRecordDetails{
        if(age>33){
            throw new RuntimeException("this is not allowed");
        }

    }*/

    public UserRecordDetails {
        hobbies=List.copyOf(hobbies);
    }

    @Override
    public void show() {
        System.out.println("Records interface implemented in records classes");
    }

    public static String getAddress() {
        return address;
    }

    public static void setAddress(String address) {
        UserRecordDetails.address = address;
    }
}
