package com.sanjay.practice.java17updates;

public sealed class Circle extends ShapeSealedTest permits CircleSealedExtensionTest {
    @Override
    public void showShape() {
        super.showShape(); // class parent class method
        // own implementation below code
        System.out.println("This is circle class show method");
    }
}
