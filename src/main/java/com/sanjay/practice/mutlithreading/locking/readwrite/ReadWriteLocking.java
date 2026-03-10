package com.sanjay.practice.mutlithreading.locking.readwrite;

import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteLocking {
    public static void main(String[] args) {
     SharedResource1 sharedResource1=new SharedResource1();
     ReadWriteLock readWriteLock=new ReentrantReadWriteLock();
     Thread thread=new Thread(()->{
         sharedResource1.producer(readWriteLock);
     });

     Thread thread2=new Thread(()->{
            sharedResource1.producer(readWriteLock);
     });
     SharedResource1 sharedResource2=new SharedResource1();
     Thread thread3=new Thread(()->{
            sharedResource2.consumer(readWriteLock);
     });

     thread.start();
     thread2.start();
     thread3.start();

    }
}
