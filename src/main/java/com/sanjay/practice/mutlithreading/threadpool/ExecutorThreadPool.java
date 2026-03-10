package com.sanjay.practice.mutlithreading.threadpool;

import java.util.concurrent.*;

public class ExecutorThreadPool {
    public static void main(String[] args) {
        ThreadPoolExecutor threadPoolExecutor=new ThreadPoolExecutor(2, 4, 10, TimeUnit.MINUTES, new ArrayBlockingQueue<>(2),
                /*new ThreadFactory() {
            @Override
            public Thread newThread(Runnable r) {
                Thread th=new Thread(r);
                th.setPriority(Thread.NORM_PRIORITY);
                th.setDaemon(false);
                return th;
            }
            // we can make custom ThreadFactory like here in lambda
        }*/
               new CustomThreadFactor()
        //, new ThreadPoolExecutor.DiscardPolicy() // inBuild  Handler
              , new CustomRejectHandler()  // custom Handler
        );

        for(int i=1;i<=7;i++){
            threadPoolExecutor.submit(()->{
                try{

                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            System.out.println("Task proceed by "+ Thread.currentThread().getName());
            });
        }

        threadPoolExecutor.shutdown();
    }
}

class CustomThreadFactor implements ThreadFactory{

    @Override
    public Thread newThread(Runnable r) {
        Thread th=new Thread(r);
        th.setPriority(Thread.NORM_PRIORITY);
        th.setDaemon(false);
        return th;
    }
}

class CustomRejectHandler implements RejectedExecutionHandler{

    @Override
    public void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {
      System.out.println("Task rejected "+ r.toString());
    }
}
