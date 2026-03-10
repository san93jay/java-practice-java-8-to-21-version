package com.sanjay.practice.interview;

import javax.swing.text.html.Option;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test {
    public static void main(String[] args) {
        //first no repeated character in  string
        String str="sanjay";
        Map<Character, Long> map=str.chars().mapToObj(c-> (char) c).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,
                Collectors.counting()));
        System.out.println(map);
        Optional<Character> result=map.entrySet().stream().filter(e->e.getValue()==1)
                .map(Map.Entry::getKey).findFirst();
        result.ifPresent(System.out::println);

        // longest substring with non repeated character
        String s="aaabbbccc";//"cadbzabcd";
        int res=longestNonRepeatingSubString(s);
        System.out.println(res);


        // longest substring with non repeated character using map
        String s2="aaabbbccc";//"cadbzabcd";
        int res2=longestNonRepeatingSubStringUsingMap(s2);
        System.out.println(res2);

        // Largest substring with same Characters
        String s1 = "abcdddddeff";

        int res1=longestRepeatingSubString(s1);
        System.out.println(res1);


        // account id, account number, amount,





    }

    private static int longestNonRepeatingSubStringUsingMap(String s2) {
     int max=0;
     int start=0;

     Map<Character, Integer> map=new HashMap<>();
     for(int i=0;i<s2.length();i++){
         char currentChar=s2.charAt(i);
         if(map.containsKey(currentChar)){
            start=Math.max(map.get(currentChar)+1, start);
         }
         map.put(currentChar, i);
         max=Math.max(max, i-start+1);
     }
     return max;


    }

    private static int longestRepeatingSubString(String s1) {
       int res=1, temp=1;
       for(int i=1;i<s1.length();i++){
           if(s1.charAt(i)==s1.charAt(i-1)){
               temp++;
           }else{
               res=Math.max(res, temp);
               temp=1;
           }
           res=Math.max(res, temp);
       }
       return  res;

    }

    private static int longestNonRepeatingSubString(String s) {
         int maxLen=0;
         for(int i=0;i<s.length();i++){
             int seen[]=new int[256];
             Arrays.fill(seen, 0);

             for(int j=i;j<s.length();j++){
                 if(seen[s.charAt(j)]==1){
                     break;
                 }else{
                     seen[s.charAt(j)]=1;
                     int len = j - i + 1;
                     maxLen = Math.max(maxLen, len);
                 }
             }
         }

        return maxLen;
    }
}
