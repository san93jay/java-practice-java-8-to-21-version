package com.sanjay.practice.collections;

import java.util.Arrays;

// Comparator interface use to compare two Object value using compare method


public class ComparatorTest {
    public static void main(String[] args) {
        Integer [] arr={43,1,34,2,-1};
        // (v1, v2 )  for ascending order
        // (v2, v1) for descending order
        Arrays.sort(arr, (v2, v1)-> {
            if(v1>v2){
                return 1;
            }else if(v1<v2){
                return -1;
            }else{
                return 0;
            }
        });
        Arrays.stream(arr).forEach(System.out::println);

        // exmple 2
        Car [] car=new Car[3];
        car[0]=new Car("sanjay", "Mercedes");
        car[1]=new Car("uma", "Defender");
        car[2]=new Car("pankaj", "BMW");
        // method 1
       // Arrays.sort(car, Comparator.comparing(Car::getCarName));
        //Arrays.stream(car).forEach(System.out::println);

        // Method 2 reverse order
        // compareTo method use lexicographical comparison , which is similar to alphabetical ordering. It compares the strings character by character based on their Unicode values.
        //Arrays.sort(car, (c1, c2 )-> c2.getCarType().compareTo(c1.getCarType()));
        //Arrays.stream(car).forEach(System.out::println);

        // Method 3 using custom implementation of Comparator interface in class

        Arrays.sort(car, new CarComparatorTest());
        Arrays.stream(car).forEach(System.out::println);


    }
}
