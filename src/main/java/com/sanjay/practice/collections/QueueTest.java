package com.sanjay.practice.collections;

import java.util.PriorityQueue;
import java.util.Queue;

public class QueueTest {
    public static void main(String[] args) {
        // for min heap issue resolved
        Queue<Integer> queue=new PriorityQueue<>();
        queue.add(5);
        queue.add(2);
        queue.add(8);
        queue.add(1);
        //queue.add(null);
        //queue.offer(null); // create an NullPointer Exception
        // Offer and add will throw an exception when adding null
        // if insertion failed then return false(Offer)
        queue.forEach(System.out::println);
        while(!queue.isEmpty()){
             int i=queue.poll();
             System.out.println("Remove element from Top :"+ i);
        }



        // for max heap issue

        Queue<Integer> highqueue=new PriorityQueue<>((o1, o2) -> o2-o1);
        highqueue.add(5);
        highqueue.add(2);
        highqueue.add(8);
        highqueue.add(1);
        while(!highqueue.isEmpty()){
            int i=highqueue.poll();
            System.out.println("Remove element from Top :"+ i);
        }


        // Time and space complexity
        //Add and offer O(longn)
        // peak O(1)
    }
}
