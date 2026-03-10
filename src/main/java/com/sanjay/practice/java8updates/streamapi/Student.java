package com.sanjay.practice.java8updates.streamapi;

import java.util.List;

public class Student {
  private String name;
  private String age;
  private List<StudentDepartment> studentDepartment;
  private StudentDepartment department;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public List<StudentDepartment> getStudentDepartment() {
        return studentDepartment;
    }

    public void setStudentDepartment(List<StudentDepartment> studentDepartment) {
        this.studentDepartment = studentDepartment;
    }

    public StudentDepartment getDepartment() {
        return department;
    }

    public void setDepartment(StudentDepartment department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age='" + age + '\'' +
                ", studentDepartment=" + studentDepartment +
                ", department=" + department +
                '}';
    }
}
