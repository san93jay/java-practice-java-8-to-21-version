package com.sanjay.practice.oopsbasic.classandobject;

import org.springframework.beans.factory.annotation.Value;

public class ClassAndObjectExample {

    public static void main(String[] args) {
         Student student=new Student();
         System.out.println(student.name);
         System.out.println(student.age);
         System.out.println(student.marks);

         Student student1=new Student();
         System.out.println(student.age == student1.age); // true
         System.out.println(student==student1); // false
         System.out.println(student.equals(student1)); // false
         System.out.println("-----------------");
         System.out.println(student);
         System.out.println(student1);
         System.out.println("-----------------");
        final Student student2=new Student();
        student2.name="Sanjay";
        System.out.println(student2);
        //student2=student;  // Cannot assign a value to final variable 'student2'
        // we can change object value here only
        student2.name="pankaj";
        System.out.println(student2);





    }
}
