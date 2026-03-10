package com.sanjay.practice.mutlithreading.locking.reentratntlocking;

import java.util.concurrent.locks.ReentrantLock;

// there is 4 type of locking ReentrantLock,ReadWrite, Stamped, Semaphore
public class ReentrantLocking2 {
    public static void main(String[] args) {
        ReentrantLock lock=new ReentrantLock();
        // using multiple resource
       SharedResourceType2 resourceType1=new SharedResourceType2();
        Thread thread=new Thread(()->{
            resourceType1.producer(lock);
        });

        SharedResourceType2 resourceType2=new SharedResourceType2();
        Thread thread2=new Thread(()->{
            resourceType2.producer(lock);
        });

        thread.start();
        thread2.start();
        // Output
       /* Lock acquired by : Thread-1
        Lock acquired by : Thread-0
        Lock release by : Thread-1
        Lock release by : Thread-0*/
    /*    System.out.println(resourceType1.getCount());
        System.out.println(resourceType2.getCount());*/
        // we created multiple resource so every thread have own locking
         System.out.println("-------------------------------");
        // second way only one resource with multiple thread

        SharedResourceType2 resourceType3=new SharedResourceType2();
        Thread thread3=new Thread(()->{
            resourceType3.producer(lock);
        });
        Thread thread4=new Thread(()->{
            resourceType3.producer(lock);
        });

        thread3.start();
        thread4.start();
 /*       System.out.println(resourceType3.getCount());*/
        System.out.println("-------------------------------");
        // output
       /* Lock acquired by : Thread-2
        Lock release by : Thread-2
        Lock acquired by : Thread-3
        Lock release by : Thread-3*/

    }
}
