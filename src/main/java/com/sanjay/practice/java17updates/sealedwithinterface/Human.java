package com.sanjay.practice.java17updates.sealedwithinterface;

public sealed interface Human permits Sanjay, Pankaj, Atharva{
    public void showDetails();
}
