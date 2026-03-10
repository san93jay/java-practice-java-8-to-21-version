package com.sanjay.practice.generics;

import java.util.ArrayList;

public class GenericMainClass {
    public static void main(String[] args) {
        ArrayList<Generic> g=new ArrayList<>();
        // Raw type , it's store an Object
        Generic<?> g1=new Generic<>(10);
        Generic<?> g2=new Generic<>("Hello Sanjay");
        g.add(g1);
        g.add(g2);
        //int i=g.get(0).getValue();
        // solution is Type casting
         int i=(int)g.get(0).getValue();
        //String s=g.get(1).getValue();
        String s=(String)g.get(1).getValue();
        System.out.println(i);

        System.out.println(s);

    }

}
