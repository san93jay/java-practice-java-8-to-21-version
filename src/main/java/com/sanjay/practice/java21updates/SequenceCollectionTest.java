package com.sanjay.practice.java21updates;

import java.util.ArrayList;
import java.util.List;
import java.util.SequencedCollection;

public class SequenceCollectionTest {
    public static void main(String[] args) {
        SequencedCollection<String> sequencedCollection=new ArrayList<>();
        sequencedCollection.addFirst("Sanjay");
        sequencedCollection.addFirst("Uma");
        //System.out.println(sequencedCollection);
        sequencedCollection.reversed();
        System.out.println(sequencedCollection);

        List<String> list=new ArrayList<>();
        list.addFirst("Atharva");
        list.addFirst("Yudhav");
        System.out.println("Original List");
        System.out.println(list);
        System.out.println("reversed List");
        System.out.println(list.reversed()); // doesn't change original behavior of list
        System.out.println("after reversed");

        System.out.println(list);


    }
}
