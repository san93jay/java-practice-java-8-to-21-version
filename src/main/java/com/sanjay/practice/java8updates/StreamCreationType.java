package com.sanjay.practice.java8updates;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamCreationType {
    public static void main(String[] args) {
        // using collections
        List<String> list=new ArrayList<>();
        list.add("sanjay");
        list.add("uma");
        list.add("atharva");
        list.add("Yudhav");
        Stream<String> listStream=list.stream();

        // stream creation using array
        int [] arr={1,2,4,5,7};
        Stream<Integer> listArr= Arrays.stream(arr).boxed();


        Integer [] ar={3,6,4,5,7};
        Stream<Integer> arrList=Arrays.stream(ar);

        // Using static method
        Stream<Integer> staticStream=Stream.of(1,5,4,6);

        // Using Stream Builder
        Stream.Builder<String> streamBuilder=Stream.builder();
        streamBuilder.add("sanjay").add("uma");
        Stream<String> builderStream=streamBuilder.build();

        // Using Stream Iterate

        Stream<Integer> iterateStream=Stream.iterate(10, (Integer n)-> n+500).limit(5);



    }
}
