
package com.sanjay.practice.java8updates.completablefutureImpl;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.stream.Collectors;
import java.util.stream.Stream;

// future is an interface which used to get result of async task
//
public class FutureTest {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        // with no return
        CompletableFuture<Void> future= CompletableFuture.runAsync(()->System.out.println("No return in runAsync method"));
        future.get();
        //System.out.println(future.acceptEither(, System.out::println));

        // with return
        CompletableFuture<String> future1= CompletableFuture.supplyAsync(()->
            "Hello Sanjay Vishwakarma"
        ).thenApplyAsync((e)->
             e +" "+ "in your future"
        ); // we can make chaining using thenApply or thenApplyAsync
         System.out.println(future1.get());

         // when we don't want to return any result then we use thenAccept or thenAcceptAsync method
        future1.thenAccept((s)-> System.out.println("without return " +s));
        future1.get();

        // if we neither need the value of the computation nor want to return some value at the end of the chain, then we can pass a Runnable lambda to the thenRun method
        future1.thenRun(()-> System.out.println("No entry and no return"));
        future1.get();
        // combining future
        // when we need to maintain result order then use thenCompose or thenComposeAsync
        //we use the thenCompose method to chain two Futures sequentially in short

        CompletableFuture<String> composeFuture=CompletableFuture.supplyAsync(()-> "Hello Sanjay").thenCompose((s)->CompletableFuture.supplyAsync(()-> s + " "+" To combine sequentially result"));
        String result= composeFuture.get();
        System.out.println(result);

        CompletableFuture<String> helloFuture
                = CompletableFuture.supplyAsync(() -> "Hello");
        CompletableFuture<String> greetingFuture
                = CompletableFuture.supplyAsync(() -> "World");

        CompletableFuture<String> combinedFuture
                = helloFuture.thenCombine(
                greetingFuture, (m1, m2) -> m1 + " :  " + m2);

        System.out.println(combinedFuture.get());

        // thenCompose (flatMap) method receives a function that returns another object of the same type
        String str="Hello";
        CompletableFuture<String> combineMultipleIndependentFutureInSingleComposeFutureResult=CompletableFuture.supplyAsync(( )->  str)
                .thenCombine(CompletableFuture.supplyAsync( () -> " World"), (s1, s2) -> s1 + s2);
        String result1=combineMultipleIndependentFutureInSingleComposeFutureResult.get();
        System.out.println(result1);




        // thenApply() vs thenCompose()
        // thenApply-> We can use this method to work with the result of the previous call
        // thenCompose-> uses the previous stage as the argument


        //Multiple Futures in Parallel we use allOf static method allows to wait for the completion of all of the Futures provided as a var-arg
        CompletableFuture<String> future2
                = CompletableFuture.supplyAsync(() -> "Hello");
        CompletableFuture<String> future3
                = CompletableFuture.supplyAsync(() -> "Beautiful");
        CompletableFuture<String> future4
                = CompletableFuture.supplyAsync(() -> "World");

        CompletableFuture<Void> combinedFuture1
                = CompletableFuture.allOf(future2, future3, future4);
        System.out.println(combinedFuture1.get());
        // output null because it doesn't return any value

        // when we need combine result of all future then we use CompletableFuture.join() method with java 8

        String combinedResult=Stream.of(future2, future3, future4).map(CompletableFuture::join).collect(Collectors.joining(" "));
        System.out.println(combinedResult);

         // Combine as List

        List<String > listString=Stream.of(future2, future3, future4).map(CompletableFuture::join).collect(Collectors.toList());
        System.out.println(listString);

        // Handling Errors
        // we use the handle method to provide a default value when the asynchronous computation of a greeting was finished with an error

        String name = null;
        CompletableFuture<String> completableFuture
                =  CompletableFuture.supplyAsync(() -> {
            if (name == null) {
                throw new RuntimeException("Computation error!");
            }
            return "Hello, " + name;
        }).handle((s, t) -> s != null ? s : t.getMessage()/* "Hello, Mr. Stranger!"*/);

        System.out.println(completableFuture.get());

        //java.lang.RuntimeException: Computation error!

    }
}
