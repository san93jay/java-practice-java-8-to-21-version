package com.sanjay.practice.collections;

import java.util.Comparator;

public class CarComparatorTest implements Comparator<Car> {
    @Override
    public int compare(Car o1, Car o2) {
        return o1.getCarName().compareTo(o2.getCarName());
    }
}
