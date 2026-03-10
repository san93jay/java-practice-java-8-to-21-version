package com.sanjay.practice.java17updates;

// permits should be direct subclass of sealed class or interface
// permits type should be final, sealed and non-sealed
// All permits type should be present (future class or interfaces not considered )
//A sealed class is a technique that limits the number of classes that can inherit the given class. This means that only the classes designated by the programmer can inherit from that particular class, thereby restricting access to it.
// In one words -> Sealing allows classes and interfaces to define their permitted subtypes.
//Steps to Create a Sealed Class
//Define the class that you want to make a seal.
//Add the "sealed" keyword to the class and specify which classes are permitted to inherit it by using the "permits" keyword.


public sealed class ShapeSealedTest permits Rectangle, Square, Circle {
    public void showShape(){
        System.out.println("Show shape for Sealed Class");
    }
}
