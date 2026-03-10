package com.sanjay.practice.mutlithreading.compatibleTest;

import java.util.concurrent.*;

public class FutureTest {
    public static void main(String[] args) {
        ThreadPoolExecutor threadPoolExecutor=new ThreadPoolExecutor(1,1,1, TimeUnit.HOURS, new ArrayBlockingQueue<>(10), Executors.defaultThreadFactory(), new ThreadPoolExecutor.AbortPolicy());
      Future<?> futureResult=  threadPoolExecutor.submit(()->{
            System.out.println("This is task which is executed ");
        });

      System.out.println(futureResult.isDone());

      // virtual thread
      Thread t1=Thread.ofVirtual().start(()->{

      });

      // second way
        try(ExecutorService executorService=Executors.newVirtualThreadPerTaskExecutor()){

            executorService.submit(()->{

            });
        }

    }
}
