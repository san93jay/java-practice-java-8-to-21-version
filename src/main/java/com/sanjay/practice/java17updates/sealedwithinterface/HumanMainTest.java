package com.sanjay.practice.java17updates.sealedwithinterface;

public class HumanMainTest {
    public static void main(String[] args) {
        Human human=new Pankaj();
        human.showDetails();
        // output-> Pankaj method calling

        // implementing interface here because Sanjay is an interface
        Human human1=new Sanjay() {
            @Override
            public void showDetails() {
            System.out.println("Sanjay Interface called itself");
            }
        };
        human1.showDetails();
        // Output-> Sanjay Interface called itself

        Atharva atharva=new Atharva();
        atharva.showDetails();
        // Output-> Atharva class called
    }
}
