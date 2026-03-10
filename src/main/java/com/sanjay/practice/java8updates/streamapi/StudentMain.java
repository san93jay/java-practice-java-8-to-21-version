package com.sanjay.practice.java8updates.streamapi;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StudentMain {
    public static void main(String[] args) {
        StudentDepartment department=new StudentDepartment();
        department.setDptName("HR");
        department.setDptType("HR");
        department.setDeptHead("Uma");

        StudentDepartment department1=new StudentDepartment();
        department1.setDptName("IT");
        department1.setDptType("IT");
        department1.setDeptHead("Sanjay");
        List<StudentDepartment> studentDepartmentList=new ArrayList<>();
        studentDepartmentList.add(department);
        studentDepartmentList.add(department1);

        Student student=new Student();
        student.setName("Sanjay");
        student.setAge("32");
        //student.setStudentDepartment(studentDepartmentList);
        student.setDepartment(department1);

        List<Student> list=new ArrayList<>();
        list.add(student);
        // Group employees by department
//       Map<String, List<Student>> studentMap=list.stream().collect(Collectors.groupingBy(Student:: getName, Collectors.groupingBy(Student::getDepartment)));
//       System.out.println(studentMap);

       Map<String, List<Student>> studentList= list.stream().collect(Collectors.groupingBy((student1 -> student1.getDepartment().getDptName())));
       System.out.println(studentList);
        /*

        // Accumulate names into a List
List<String> list = people.stream()
  .map(Person::getName)
  .collect(Collectors.toList());

// Accumulate names into a TreeSet
Set<String> set = people.stream()
  .map(Person::getName)
  .collect(Collectors.toCollection(TreeSet::new));

// Convert elements to strings and concatenate them, separated by commas
String joined = things.stream()
  .map(Object::toString)
  .collect(Collectors.joining(", "));

// Compute sum of salaries of employee
int total = employees.stream()
  .collect(Collectors.summingInt(Employee::getSalary));

// Group employees by department
Map<Department, List<Employee>> byDept = employees.stream()
  .collect(Collectors.groupingBy(Employee::getDepartment));

// Compute sum of salaries by department
Map<Department, Integer> totalByDept = employees.stream()
  .collect(Collectors.groupingBy(Employee::getDepartment,
                                 Collectors.summingInt(Employee::getSalary)));

// Partition students into passing and failing
Map<Boolean, List<Student>> passingFailing = students.stream()
  .collect(Collectors.partitioningBy(s -> s.getGrade() >= PASS_THRESHOLD));


Map<String, List<Person>> peopleByCity
    = personStream.collect(Collectors.groupingBy(Person::getCity));
The following will classify Person objects by state and city, cascading two Collectors together:
Map<String, Map<String, List<Person>>> peopleByStateAndCity
    = personStream.collect(Collectors.groupingBy(Person::getState,
                                                 Collectors.groupingBy(Person::getCity)));
        */

    }
}
