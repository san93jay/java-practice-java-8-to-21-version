package com.sanjay.practice.java17updates;

public class SealedMainTest {
    public static void main(String[] args) {
        ShapeSealedTest shapeSealedTest=new ShapeSealedTest();
        shapeSealedTest.showShape();
        // output-> Show shape for Sealed Class

        // Create Object of circle using parent class
        // Override show method of parent class
        ShapeSealedTest sealedTest=new Circle();
        sealedTest.showShape();

        // output-> This is circle class show method
        //          Show shape for Sealed Class

        // Create Object of circle class itself
        Circle circle=new Circle();
        circle.showShape();
        // output-> This is circle class show method

        Square square=new Square();
        square.showShape();
        // Output -> Show shape for Sealed Class


    }
}
