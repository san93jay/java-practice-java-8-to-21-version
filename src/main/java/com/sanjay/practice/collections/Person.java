package com.sanjay.practice.collections;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

@Data
@Getter
@Setter
public class Person {
    private String name;
    private int age;
    public Person(String name, int age){
        this.name=name;
        this.age=age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public boolean equals(Object o){
        if (this==o){
            return true;
        }

        if(o==null || this.getClass()!=o.getClass()){
            return false;
        }
        Person p=(Person) o;
        //return (this.name==p.name) && this.age==p.age);
        return (p.name.equals(this.name) && p.age==this.age);
    }


    public int hashCode(){
        return Objects.hash(name, age);
    }
}
