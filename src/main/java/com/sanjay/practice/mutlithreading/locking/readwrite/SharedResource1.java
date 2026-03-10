package com.sanjay.practice.mutlithreading.locking.readwrite;

import java.util.concurrent.locks.ReadWriteLock;

public class SharedResource1 {
    private int count=0;
    public void producer(ReadWriteLock lock){
        try{
           lock.readLock().lock();
            System.out.println("read Lock acquired by : "+ Thread.currentThread().getName());
            count++;
            System.out.println(count);
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            lock.readLock().unlock();
            System.out.println("read Lock release by : "+ Thread.currentThread().getName());
        }
        System.out.println("Count value in producer :"+ count);
    }

    public void consumer(ReadWriteLock lock){
        try{
            lock.writeLock().lock();
            System.out.println("Write Lock acquired by : "+ Thread.currentThread().getName());
            count++;
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            lock.writeLock().unlock();
            System.out.println("Write Lock release by : "+ Thread.currentThread().getName());
        }
        System.out.println("Count value in consumer :"+ count);
    }
}
