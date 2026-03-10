package com.sanjay.practice.collections;

import java.util.Arrays;

public class ComparableTest {
    public static void main(String[] args) {
        BookForComparable [] arr=new BookForComparable[3];
        BookForComparable b=new BookForComparable("a", 100);
        BookForComparable b1=new BookForComparable("java", 1230);
        BookForComparable b2=new BookForComparable("ai", 2340);
        arr[0]=b;
        arr[1]=b1;
        arr[2]=b2;

        Arrays.sort(arr);
        Arrays.stream(arr).forEach(System.out::println);
    }
}
