package com.sanjay.practice.mutlithreading.locking.reentratntlocking;

import java.util.concurrent.locks.ReentrantLock;

public class SharedResourceType2 {
    private int count=0;

    public int getCount() {
        return count;
    }

    public void producer(ReentrantLock lock)
    {
        try {
            lock.lock();  // acquire lock
            System.out.println("Lock acquired by : "+ Thread.currentThread().getName());
            count++;
            Thread.sleep(4000);
        }catch (Exception e){
            // exception handle
        }
        finally {
            lock.unlock();  // release lock
            System.out.println("Lock release by : "+ Thread.currentThread().getName());
        }

        System.out.println(count);
        /*
        -------------------------------
        Lock acquired by : Thread-0
        -------------------------------
        Lock acquired by : Thread-1
        Lock release by : Thread-0
        1
        Lock release by : Thread-1
        1
        Lock acquired by : Thread-2
        Lock release by : Thread-2
        1
        Lock acquired by : Thread-3
        Lock release by : Thread-3
        2
       */


    }

}
