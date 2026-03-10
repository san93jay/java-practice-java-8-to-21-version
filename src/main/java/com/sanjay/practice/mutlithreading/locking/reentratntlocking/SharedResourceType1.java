package com.sanjay.practice.mutlithreading.locking.reentratntlocking;

import java.util.concurrent.locks.ReentrantLock;

public class SharedResourceType1 {
    ReentrantLock lock=new ReentrantLock();  // default false Fairness Policy if we put true in constructor then it will work
    // as first come , first served like  ReentrantLock(true);
    // if we create multiple resource of this class and use by multiple thread then locking will create multiple
    private int count=0;
    public void producer(){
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
    }

    public int getCount() {
        return count;
    }
}
