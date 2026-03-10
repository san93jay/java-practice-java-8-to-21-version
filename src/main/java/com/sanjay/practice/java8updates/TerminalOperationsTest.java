package com.sanjay.practice.java8updates;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class TerminalOperationsTest {
    public static void main(String[] args) {
        // forEach(Consumer<T> action) -> perform action on each element on given stream, there is no return value
        // toArray() -> collect the elements of stream into Array
        // reduce()  -> reduction on the element of stream. Perform associated aggregation function
        // first variant-> Optional<T> reduce(BinaryOperator<T> accumulator)
        List<Integer> list= Arrays.asList(1,2,4,5,6,7);
        Optional<Integer> multiply=list.stream().reduce((integer, integer2) -> integer*integer2);
        multiply.ifPresent(System.out::println);

        Optional<Integer> sum=list.stream().reduce((integer, integer2) -> integer + integer2);
        sum.ifPresent(System.out::println);
        // output-> 25
        // or

        Optional<Integer> sum1=list.stream().reduce(Integer::sum);
        sum1.ifPresent(System.out::println);
        // output-> 25

        // second variant-> T reduce(T identity, BinaryOperator<T> accumulator)
        // When using reduce with a non-empty stream, specifying an identity value (like 0 for sum) simplifies the operation without needing to handle Optional.
        List<Integer> numbers = Arrays.asList(2, 5, 8, 2);

       // Identity Value: 0, which serves as the starting value.
        int sum2=numbers.stream().reduce(0, (v1, v2)-> v1+v2);
        System.out.println(sum2);
        // output-> 17
        // or

        // Identity Value: 1 which serves as the starting value.
        int sum3=numbers.stream().reduce(1, (Integer::sum));
        System.out.println(sum3);
        // output-> 18

        // max
        // Identity Value: 9 which serves as the starting value.
        int max=numbers.stream().reduce(9, (Integer::max));
        System.out.println(max);
        // output-> 9
        // or

        // min
        // Identity Value: 0 which serves as the starting value.
        int min=numbers.stream().reduce(0, (Integer::min));
        System.out.println(min);
        // output-> 0

        // third variant-> <U> U reduce(U identity, BiFunction<U, ? super T, U> accumulator, BinaryOperator<U> combiner)
        List<String> words = Arrays.asList("Our", "Mathematical", "Universe");
        int totalLength = words.stream()
                .reduce(1,
                        (partialLength, word) -> partialLength + word.length(), // Accumulator
                        (p1, p2) -> p1 + p2); // Combiner (used in parallel streams)
        System.out.println("Total length: " + totalLength);
        // Output: Total length: 24

        // A simpler way for this specific use case is to use mapToInt()
        int totalLengthSimple = words.stream()
                .mapToInt(String::length)
                .sum();
        System.out.println("Total length 2: " + totalLengthSimple);
        // Output: Total length: 23

        // min() and max() -> find min and max element from stream based on comparator provided
        // it will return first element after comparator output (first element of list)
        //List<Integer> numbers = Arrays.asList(2, 5, 8, 1);
        Optional<Integer> minNumber=numbers.stream().min(Comparator.reverseOrder());
        minNumber.ifPresent(System.out::println);
       // output-> 8

        Optional<Integer> maxNumber=numbers.stream().max(Comparator.reverseOrder());
        maxNumber.ifPresent(System.out::println);
        // output-> 2

        Optional<Integer> minNumber1=numbers.stream().min((v1, v2)-> v1-v2);
        minNumber.ifPresent(System.out::println);
        // output-> 8

        Optional<Integer> maxNumber1=numbers.stream().min((v1, v2)-> v2-v1);
        maxNumber.ifPresent(System.out::println);
        // output-> 2

        // count() -> return the count of element present in the stream
        long countResult=numbers.stream().filter(e-> e>2).count();
        System.out.println(countResult);
        // output-> 2

        // anyMatch(Predicate<T> predicate)-> check if any value is match in stream with given predicate then return true
        // allMatch(Predicate<T> predicate) -> check if all value is match in stream with given predicate then return true
        // nonMatch(Predicate<T> predicate) -> check if any value is not match in stream with given predicate then return true
        boolean matchResult=numbers.stream().anyMatch(e-> e>3);
        System.out.println(matchResult);
        // output-> true

        boolean allMatchResult=numbers.stream().allMatch(e-> e>2);
        System.out.println(allMatchResult);
        // output-> false

        // findFirst() -> find the first element of stream
        // findAny() -> find the any element of stream








    }
}
