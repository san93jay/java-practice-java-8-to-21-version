package com.sanjay.practice.java14updates;

public class SwitchOldWayTest {
    public static void main(String[] args) {
        // old ways
        Days days=Days.SATURDAY;
        switch (days){
            case SUNDAY:
            case MONDAY:
            case TUESDAY:
                 System.out.println(6);
                 break;
            case WEDNESDAY:
                 System.out.println(2);
                 break;
            case THRUSDAY:
            case FRIYDAY:
                System.out.println(1);
                break;
            case SATURDAY:
                System.out.println(9);
                break;

        }
        // output-> 9
        // New better ways
        newWayForSwitch(days);
        // output-> 9
        // Better ways now in 14 Java
        // switch Label ex.- switch L-> Only the code from right side of Label need to be executed, if the label is matched
        // No need to add Break in each case now
        newWayFor14JavaSwitch(days);
        // output print -> 9

        // We can use it as expression means it can return a value if there is only one statement
        int count=newWayFor14JavaSwitchWithReturn(days);
        System.out.println(count);
        // If there is a block(block of code) , we can use "yield"
        // When we use switch as an expression , compiler will force us to cover all the cases;
        // If not covering then use default value or throw an exception
        // each case with "-> " is treated as independent scope
        int blockCount=newWayFor14JavaSwitchWithBlockAndReturn(Days.MONDAY);
        System.out.println(blockCount);
        // output -> if Sunday then -> Sunday not allowed
        // else -> 6



    }

    private static int newWayFor14JavaSwitchWithBlockAndReturn(Days days) {
        return switch (days){
            case SUNDAY , MONDAY, TUESDAY -> {

                if(days.equals(Days.SUNDAY)){
                    throw new IllegalStateException("Sunday not allowed");
                }
                yield 6;
            }
            case WEDNESDAY -> 2;
            case THRUSDAY , FRIYDAY-> 1;
            case SATURDAY -> 9;
            // default
            //default -> 0;
            // or
            //default -> throw new IllegalArgumentException("No allowed or fined");
        };
    }

    private static int newWayFor14JavaSwitchWithReturn(Days days) {
        return switch (days){
             case SUNDAY , MONDAY, TUESDAY -> 6;
             case WEDNESDAY -> 2;
             case THRUSDAY , FRIYDAY-> 1;
             case SATURDAY -> 9;
         };
    }


    private static void newWayFor14JavaSwitch(Days days) {

        switch (days){
            case SUNDAY , MONDAY, TUESDAY -> System.out.println(6);
            case WEDNESDAY -> System.out.println(2);
            case THRUSDAY , FRIYDAY-> System.out.println(1);
            case SATURDAY -> System.out.println(9);
        }
    }

    private static void newWayForSwitch(Days days) {
        // New better ways
        switch (days){
            case SUNDAY, MONDAY,TUESDAY:
                System.out.println(6);
                break;
            case WEDNESDAY:
                System.out.println(2);
                break;
            case THRUSDAY, FRIYDAY:
                System.out.println(1);
                break;
            case SATURDAY:
                System.out.println(9);
                break;
        }
    }
}
