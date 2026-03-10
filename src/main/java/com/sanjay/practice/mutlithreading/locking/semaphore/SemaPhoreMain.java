package com.sanjay.practice.mutlithreading.locking.semaphore;

import org.springframework.scheduling.concurrent.ThreadPoolExecutorFactoryBean;

import java.util.concurrent.*;

// particularly in scenarios with frequent reads and rare writes
//It uses stamps (long values) to manage three access modes: write, read, and optimistic read.
public class SemaPhoreMain {
    public static void main(String[] args) {
        ExecutorService executorService=new ThreadPoolExecutor(2,5,10, TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(10), Executors.defaultThreadFactory(), new ThreadPoolExecutor.AbortPolicy());
        executorService.submit(()->{

        });
    }
}
