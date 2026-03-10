package com.sanjay.practice.java8updates.streamapi.mapping;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.mapping;
import static java.util.stream.Collectors.toList;
import static org.springframework.data.util.Pair.toMap;

public class EmployeeMapping {
    public static void main(String[] args) {
        List<Employees> empList=createEmployee();

        // get map with age and name as key and person as value

        Map<String, Employees> map=empList.stream().collect(Collectors.toMap(e-> e.getName() +" - "+ e.getAge(), e->e));
        System.out.println(map);

        //their name is as key and value of all employee with That name

        Map<String, List<Employees>> empListWithName=empList.stream().collect(Collectors.groupingBy(Employees::getName));
        System.out.println(empListWithName);

        // or

        Map<String, List<Employees>> empListWithName1=empList.stream()
                .collect(Collectors.groupingBy(Employees::getName, toList()));
        System.out.println(empListWithName1);

        // their name as key and value ia all the age of people with that name

       Map<String, List<Integer>> empWithAGeList= empList.stream()
                .collect(Collectors.groupingBy(Employees::getName, Collectors.mapping(Employees::getAge, toList())));
       System.out.println(empWithAGeList);

       // their name with each department

        Map<String, List<String >> empWithDepartment=empList.stream()
                .collect(Collectors.groupingBy(Employees::getName,
                        Collectors.mapping(e->e.getDepartment().getDptName(), toList())));
        System.out.println(empWithDepartment);


        // employee name wih department list

        Map<String, List<Department>> empWithDptList=empList.stream()
                                                             .collect(Collectors.groupingBy(Employees::getName, mapping(Employees::getDepartment, toList())));
        System.out.println(empWithDptList);


        // sort by employee salary in asc order
        // first way

        List<Employees> empInAscOrder=empList.stream().sorted(Comparator.comparing(Employees::getSalary)).toList();
        System.out.println(empInAscOrder);

        //second way
        List<Employees> empInAscOrder1=empList.stream().sorted((e1,e2)-> Double.compare(e1.getSalary(), e2.getSalary())).collect(Collectors.toList());
        System.out.println(empInAscOrder1);
        // or
        List<Employees> empInAscOrder2=empList.stream().sorted(Comparator.comparingDouble(Employees::getSalary)).collect(Collectors.toList());
        System.out.println(empInAscOrder2);


        // sort by employee salary in desc order
        // first way
        List<Employees> reversedEmp=empList.stream()
                                           .sorted(Comparator.comparing(Employees::getSalary).reversed())
                                           .collect(Collectors.toList());
        System.out.println(reversedEmp);

        // second way
        List<Employees> reversedEmp2= empList.stream()
                .sorted(Comparator.comparingDouble(Employees::getSalary).reversed())
                .collect(Collectors.toList());
        System.out.println(reversedEmp2);

        // third way
        List<Employees> reversedEmp3= empList.stream()
                .sorted((e,e1)->Double.compare(e1.getSalary(),e.getSalary()))
                .collect(Collectors.toList());
        System.out.println(reversedEmp3);

        // find max salary from list of employee
        Optional<Integer> salary=empList.stream().max(Comparator.comparing(Employees::getSalary)).map(Employees::getSalary);
        salary.ifPresent(System.out::println);

        // second way

        Optional<Integer> salaryAsMax=empList.stream().sorted(Comparator.comparing(Employees::getSalary).reversed()).map(Employees::getSalary).findFirst();
        salaryAsMax.ifPresent(System.out::println);

        // employee name with min salary
        Optional<Employees> empMinSalary=empList.stream().min(Comparator.comparing(Employees::getSalary));
        empMinSalary.ifPresent(System.out::println);

        // sort by name
        List<String> sortByName=empList.stream().sorted(Comparator.comparing(Employees::getName)).map(Employees::getName).collect(toList());
        System.out.println(sortByName);


        // second way
        List<String> sortByName1=empList.stream()
                .sorted((e,e1)-> e.getName().compareTo(e1.getName()))
                .map(Employees::getName)
                .collect(toList());
        System.out.println(sortByName1);


        // reverse order
        List<String> sortByNameDesc2=empList.stream()
                .sorted((e,e1)-> e1.getName().compareTo(e.getName()))
                .map(Employees::getName)
                .collect(toList());
        System.out.println(sortByNameDesc2);


        // second way

        List<String> sortByNameDesc3=empList.stream()
                .sorted(Comparator.comparing(Employees::getName).reversed())
                .map(Employees::getName)
                .collect(toList());
        System.out.println(sortByNameDesc3);

       Map<String, Long> mapWithNameAndCount= empList.stream()
                .collect(Collectors.groupingBy(Employees::getName, Collectors.counting()));
       System.out.println(mapWithNameAndCount);

       String str="abcdabd";
       Map<Character, Long> charCounting=str.chars().mapToObj(e->(char) e).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
       System.out.println(charCounting);

       // first repeated char
        Optional<Character> firstRepeatedChars=charCounting.entrySet().stream().filter(e-> e.getValue()>=2).map(Map.Entry::getKey).findFirst();
        firstRepeatedChars.ifPresent(System.out::println);


    }

    private static List<Employees> createEmployee() {
        return Arrays.asList(
                new Employees(1, "Sara", "FeMale", 32 , new Department(1,"IT","ITIS"),30000),
                new Employees(2, "Sara", "FeMale", 34 , new Department(2,"Testing","ITIS"), 30000 ),
                new Employees(3, "Bob", "Male", 32 , new Department(3,"IT","Security"),40000 ),
                new Employees(4, "Paula", "FeMale", 30 , new Department(4,"QA","ITIS"),20000),
                new Employees(5, "Paul", "Male", 32 , new Department(5,"QA","Manager") , 5000),
                new Employees(6, "Jack", "Male", 32  , new Department(6,"Business","Security"),9000),
                new Employees(7, "Jack", "Male", 22  , new Department(7,"Business","Manager"),4000),
                new Employees(8, "Jill", "Male", 20 , new Department(8,"IT","ITIS"),3000),
                new Employees(9, "Sanjay", "Male", 34 , new Department(9,"UAT","M"),80000)
        );
    }
}
