package com.sanjay.practice.mutlithreading.locking.reentratntlocking;

// there is 4 type of locking ReentrantLock,ReadWrite, Stamped, Semaphore
public class ReentrantLocking {
    public static void main(String[] args) {
        // using multiple resource
/*        SharedResourceType1 resourceType1=new SharedResourceType1();
        Thread thread=new Thread(()->{
            resourceType1.producer();
        });

        SharedResourceType1 resourceType2=new SharedResourceType1();
        Thread thread2=new Thread(resourceType2::producer);

        thread.start();
        thread2.start();*/
        // Output
       /* Lock acquired by : Thread-1
        Lock acquired by : Thread-0
        Lock release by : Thread-1
        Lock release by : Thread-0*/
        // we created multiple resource so every thread have own locking
         System.out.println("-------------------------------");
        // second way only one resource with multiple thread

        SharedResourceType1 resourceType3=new SharedResourceType1();
        Thread thread3=new Thread(resourceType3::producer);
        Thread thread4=new Thread(resourceType3::producer);

        thread3.start();
        thread4.start();
        System.out.println(resourceType3.getCount());
        System.out.println("-------------------------------");
    }
}
