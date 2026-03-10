package com.sanjay.practice.java16updates;

//No interface expected here , class can't extends and interface it's needs to implements one or more interfaces in Record class
public record UserRecordsDetailsForextendsUserInterface(String name, int age) implements Comparable<UserRecordsDetailsForextendsUserInterface>{
    @Override
    public int compareTo(UserRecordsDetailsForextendsUserInterface o) {
      /*  if(o.age>this.age){
            return 1;
        }else if(o.age<this.age){
            return -1;
        }else
        {
            return 0;
        }*/
        return (o.compareTo(this));
    }
}
