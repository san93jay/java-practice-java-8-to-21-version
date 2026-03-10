package com.sanjay.practice.collections;

import java.util.*;
import java.util.stream.Collectors;

public class ComparatorAndComparableTest {
    public static void main(String[] args) {

        //ternary operator test
        int x=3;
        int y=1;
       int res= (x<y ? -1: ((x==y)? 0: 1));
       System.out.println(res);


        // Arrays.sort(); it's internally used Quick Sort for sorting
        Integer [] arr={3,4,1,6,2};
        Arrays.sort(arr);
        List<Integer> list=Arrays.stream(arr).sorted().collect(Collectors.toCollection(ArrayList::new));
        System.out.println(list);


        Car [] car=new Car[3];
        car[0]=new Car("sanjay", "Mercedes");
        car[1]=new Car("uma", "Defender");
        car[2]=new Car("pankaj", "BMW");
        //car[3]=new Car("car4", "Jaguar");

        //Arrays.sort(car);  // Not possible to compare whole Object
        //class com.sanjay.java.practice.collections.Car cannot be cast to class java.lang.Comparable (com.sanjay.java.practice.collections.Car is in unnamed module of loader 'app'; java.lang.Comparable is in module java.base of loader 'bootstrap')
        //System.out.println(car.toString());
        // to Fetch car Name in List
        List<String> nameList=Arrays.stream(car).map(Car::getCarName).collect(Collectors.toList());
        nameList.forEach(System.out::println);

        // Convert in new Collection Type
        //Set<Car> carSet=Arrays.stream(car).collect(Collectors.toCollection(TreeSet::new)); // it's creating issue for comparing an Object , we should implement Comparable on class  or in stream api
        //System.out.println(carSet);
        // below code no need to use map
       // Set<Car> cList=Arrays.stream(car).map(e->Comparator.comparing(Car::getCarName).thenComparing((o1, o2) -> o2.getCarType().compareTo(o1.getCarType())
        //)).collect( Collectors.toCollection(TreeSet::new));
       // correct ans
        Set<Car> cList=Arrays.stream(car).
                collect(Collectors.toCollection(()-> new TreeSet<>(Comparator.comparing(Car::getCarName)
                        //.thenComparing((o1, o2) -> o2.getCarType().compareTo(o1.getCarType()))
                )));

        System.out.println(cList);

        Set<Car> bothList=Arrays.stream(car).
                collect(Collectors.toCollection(()-> new TreeSet<>(Comparator.comparing(Car::getCarName)
                        .thenComparing((o1, o2) -> o2.getCarType().compareTo(o1.getCarType()))
                )));

        System.out.println(bothList);


        // Custom Person test for comparable

        Person p=new Person("sanjay", 32);
        Person p1=new Person("Sanjay", 32);

        System.out.println(p.equals(p1));
        List<Person> pList=new ArrayList<>();
        pList.add(p);
        pList.add(p1);
        //TreeSet<Person> pSet=pList.stream().collect(Collectors.toCollection(TreeSet::new));

        TreeSet<Person> pSet=pList.stream().collect(Collectors.toCollection(()-> new TreeSet<>(Comparator.comparing(Person::getName))));
        System.out.println(pSet);




    }
}
