package com.sanjay.practice.java8updates.streamapi.general;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class GeneralQuestions {
    public static void main(String[] args) {
        //We have a list of integers. Find out all the numbers starting with
        // 1 using stream function
        // 11, 18, 20, 24, 85, 66, 13
        List<Integer> list= Arrays.asList(11, 18, 20, 24, 85, 66, 13);
        List<String> result=  list.stream().map(e->Integer.toString(e)).filter(s -> s.startsWith("1")).collect(Collectors.toList());
        System.out.println(result);


      // Write a java program to find sum of even numbers
      // and sum of odd numbers in a given list using java 8 streams.
       List<Integer> list1=Arrays.asList(12,1,4,13,8,7,5,9,24,6);

       long evenSums= list1.stream().filter(e -> e % 2 == 0).mapToInt(Integer::intValue).sum();
       System.out.println(evenSums);

       // How to find duplicate elements in a given integers list in java
       // using Streams function.
        List<Integer> list2=Arrays.asList(12,1,4,1,8,2,5,2,24,2);

       Map<Integer, Long> resultMap= list2.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
       List<Integer> integerList=resultMap.entrySet().stream().filter(m-> m.getValue()>1).
               map(Map.Entry::getKey).collect(Collectors.toList());
       System.out.println(integerList);
    }
}
