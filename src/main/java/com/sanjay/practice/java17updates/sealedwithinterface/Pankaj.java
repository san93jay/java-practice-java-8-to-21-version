package com.sanjay.practice.java17updates.sealedwithinterface;
// Sealed class must have subclasses in case of Interface sealed class or make non-sealed
// method must be implemented
public non-sealed class Pankaj implements Human{

    @Override
    public void showDetails() {
      System.out.println("Pankaj method calling");
    }
}
