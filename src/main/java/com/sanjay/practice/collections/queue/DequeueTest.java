package com.sanjay.practice.collections.queue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ConcurrentLinkedDeque;

public class DequeueTest {
    public static void main(String[] args) {

        // Insertion
        Deque<Integer> arrayDeque=new ArrayDeque<>();
        arrayDeque.addLast(10);
        arrayDeque.addLast(40);
        arrayDeque.addLast(20);
        arrayDeque.addLast(2);

        System.out.println(arrayDeque);
        // Deletion
        int removeFirst=arrayDeque.removeFirst();
        System.out.println(removeFirst);

        // Insertion as LIFO

        Deque<Integer> arrayDequeAsStack=new ArrayDeque<>();
        arrayDequeAsStack.addFirst(2);
        arrayDequeAsStack.addFirst(4);
        arrayDequeAsStack.addFirst(3);
        arrayDequeAsStack.addFirst(7);
        arrayDequeAsStack.addFirst(1);
        System.out.println(arrayDequeAsStack);
        // Peek First(fetch first but data will remain same place)
        System.out.println(arrayDequeAsStack.peekFirst());

        System.out.println(arrayDequeAsStack);

        // Deletion
        int removeFirstAsStack=arrayDequeAsStack.removeFirst();
        System.out.println(removeFirstAsStack);

        System.out.println(arrayDequeAsStack);


        // ConcurrentLinkedDeque for Thread

        ConcurrentLinkedDeque<String> stringConcurrentLinkedDeque=new ConcurrentLinkedDeque<>();
        stringConcurrentLinkedDeque.addFirst("sanjay");
        stringConcurrentLinkedDeque.addFirst("uma");
        stringConcurrentLinkedDeque.addFirst("Atharva");
        stringConcurrentLinkedDeque.addFirst("yudhav");
        System.out.println(stringConcurrentLinkedDeque);


    }
}
