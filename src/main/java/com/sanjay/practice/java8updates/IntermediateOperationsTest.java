package com.sanjay.practice.java8updates;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class IntermediateOperationsTest {
    public static void main(String[] args) {
        // Filter method filter(Predicates<T>) filter


        List<Employee> employeeList=new ArrayList<>();
        employeeList.add(new Employee(1, "Sanjay", 32));
        employeeList.add(new Employee(2, "Atharva", 3));
        employeeList.add(new Employee(3, "Yudhav", 1));

        List<Employee> filterEmp=employeeList.stream().filter(emp->emp.getEmpAge()> 2).collect(Collectors.toList());
        filterEmp.stream().forEach(System.out::println);

        // map(Function<T,R> mapper)
        // It is used for transform the stream Object
        // Employee  to String params
        ArrayList<String> employeeStringArrayList=employeeList.stream().map(emp-> emp.getEmpName().toLowerCase()).collect(Collectors.toCollection(ArrayList::new));
        employeeStringArrayList.stream().forEach(System.out::println);

        // Transform employee to new Employee
        List<Employee> employeeList1 = employeeList.stream().map(employee -> new Employee(employee.getId(), employee.getEmpName().toUpperCase(), employee.getEmpAge())).collect(Collectors.toCollection(ArrayList::new));
        employeeList1.stream().forEach(System.out::println);

         // flatMap(Function<T, Stream<R>> mapper) used to iterate over an element of complex collection and helps to flatten
        // when we have list of list or any type of collection inside collection then use flatMap to parallel processing and then stream combine all streams into single output stream
        // The flatMap() operation has the effect of applying a one-to-many transformation to the elements of the stream, and then flattening the resulting elements into a new stream
        List<List<String>> listOfList= Arrays.asList(Arrays.asList("Hello", "sanjay", "vishwakarma"), Arrays.asList("how", "are", "you"), Arrays.asList("how's", "your", "interview", "going", "on"));
        List<String> resultList=listOfList.stream().flatMap(list->list.stream().filter(e->e.contains("sanjay")).map(String::toUpperCase)).collect(Collectors.toCollection(ArrayList::new));
        resultList.stream().forEach(System.out::println);

       // Get in full sentence
        ArrayList<String> senetenceList=listOfList.stream().flatMap(list-> list.stream().map(e->e.concat(","))).collect(Collectors.toCollection(ArrayList::new));
        System.out.println(senetenceList);
        // output -> [Hello,, sanjay,, vishwakarma,, how,, are,, you,, how's,, your,, interview,, going,, on,]

        ArrayList<String> senetenceList1=listOfList.stream().flatMap(list-> list.stream().map(e->e.replace(",",""))).collect(Collectors.toCollection(ArrayList::new));
        System.out.println(senetenceList1);

        // output-> [Hello, sanjay, vishwakarma, how, are, you, how's, your, interview, going, on]

        // distinct -> Get Unique value of list object(remove duplicates from stream)

        int arr[]={4,2,4,7,5,9,1,8};  // used boxed() method to get from IntStream to Stream<Integer>
        ArrayList<Integer> distinctList=Arrays.stream(arr).distinct().boxed().collect(Collectors.toCollection(ArrayList::new));
        distinctList.stream().forEach(System.out::println);
        // if used Integer[] arr={4,2,4,7,5,9,1,8}; then no need to used boxed()
        System.out.println("--------------------");
        Integer[] arr1={4,2,4,7,5,9,1,8};
        ArrayList<Integer> distinctList1=Arrays.stream(arr1).distinct().collect(Collectors.toCollection(ArrayList::new));
        distinctList1.stream().forEach(System.out::println);


        // sorted() -> for sorting the elements by default ascending order
        Integer[] arr2={4,2,4,7,5,9,1,8};
        // it is giving compatibility issue due to Java arrays are not part of the Collection hierarchy. Even though Integer[] holds objects, the Java compiler cannot automatically treat an array as a Collection<T> to satisfy a functional interface or method signature
       /* Integer[] sortedArr = Arrays.stream(arr2).sorted().collect(Collectors.toCollection(
                        () -> new Integer[arr2.length] // Supplier to create the result array
                ));*/

        List<Integer> sortedArrList = Arrays.stream(arr2).sorted().collect(Collectors.toCollection(ArrayList::new));
        System.out.println(sortedArrList);
        // output-> [1, 2, 4, 4, 5, 7, 8, 9]
        // for descending order
        List<Integer> sortedArrList1 = Arrays.stream(arr2).sorted((v1, v2)-> v2-v1).collect(Collectors.toCollection(ArrayList::new));
        System.out.println(sortedArrList1);
        // output -> [9, 8, 7, 5, 4, 4, 2, 1]

        // peek(Consumer<T> accept ) -> It is used to see intermediate results of stream which is getting processed.

        List<Integer> aList=Arrays.asList(2,4,3,6,7,8);
        List<Integer> peekList= aList.stream().filter(e-> e>2).sorted().peek((value)-> System.out.print(value +" ")).peek((e)->System.out.print("----")).map((e)-> e*2).collect(Collectors.toCollection(ArrayList::new));
        System.out.println(peekList);
        // output -> 3 ----4 ----6 ----7 ----8 ----[6, 8, 12, 14, 16]


        // limit(long maxSize) -> truncate the stream, to get no longer than given max size
        List<Integer> limitList=aList.stream().limit(3).collect(Collectors.toCollection(ArrayList:: new));
        System.out.println(limitList);
        // output-> [2, 4, 3]

        // skip(long n) -> it is used for skip first n elements of stream
        //List<Integer> aList=Arrays.asList(2,4,3,6,7,8);
        List<Integer> skipList=aList.stream().skip(2).collect(Collectors.toCollection(ArrayList::new));
        System.out.println(skipList);

        // output-> [3, 6, 7, 8]
        // mapToint(ToIntFunction<T> mapper)  -> helps to work with primitive int data type

        List<String> stringList=Arrays.asList("1","2","3","4");
        IntStream intStreamResult=  stringList.stream().mapToInt(Integer::parseInt);
        // convert IntStream to Integer Stream using boxed() method otherwise not able to collect in ArrayList
        ArrayList<Integer> stringToList=intStreamResult.boxed().collect(Collectors.toCollection(ArrayList::new));
        System.out.println(stringToList);
        // stream has already been operated upon or closed
       /* int arrString[]=intStreamResult.toArray();
        Arrays.stream(arrString).forEach(System.out::println);*/

        IntStream intStreamResult1= stringList.stream().mapToInt(Integer::parseInt);
       int intArray[]= intStreamResult1.toArray();
       Arrays.stream(intArray).forEach(System.out::println);
       System.out.println("---------");
       // second type of example
        int numArray[]={1,2,3,4};
        IntStream middleResult=Arrays.stream(numArray);
        int finalArray[]= middleResult.filter(value -> value>2).toArray();
        // middleResult stream already closed so we can't get toArray();
        /*middleResult.filter(value -> value>2)
       int finalArray[]= middleResult.toArray();
       for(int i:finalArray){
           System.out.println(i);
       }*/

        for(int i:finalArray){
            System.out.println(i);
        }

    }

}
