package com.sanjay.practice.basic.strings;

public class stringChecks {
    public static void main(String[] args) {
        String s=new String("Sanjay");
        String s1="Sanjay";
        String s2=new String("Sanjay");
        String s3=new String("Sanjay").intern();
        String s4=new String("Pankaj");

        System.out.println(s.equals(s1));
        System.out.println(s==s1);
        System.out.println(s.equals(s2));
        System.out.println(s.equals(s3));
        System.out.println(s.equals(s4));
        System.out.println(s==s2);
        System.out.println(s==s4);
        System.out.println(s1==s3);


    }
}
