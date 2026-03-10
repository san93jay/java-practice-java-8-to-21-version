package com.sanjay.practice.interview;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TestingMa {
    public static void main(String[] args) {
      String str="abas114532758";
      String s=str.replaceAll("\\D+", ""); // only int
      Map<Character, Long> map=s.chars().mapToObj(e->(char)e).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(map);
        String s1=str.replaceAll("\\d", ""); // only string
        List<Character> list=s1.chars().mapToObj(t-> (char) t).toList();
        System.out.println(list);
        Map<Character, Long> newMap=s1.chars().mapToObj(t-> (char) t).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(newMap);
    }
}
