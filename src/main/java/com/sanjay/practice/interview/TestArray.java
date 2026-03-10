package com.sanjay.practice.interview;

public class TestArray {
    public static void main(String[] args) {
        // 7,1,5,3,6,4
        int prices[]={7,1,5,3,6,4};
        int maxPrfit=0;
        int minPrice=Integer.MAX_VALUE;
        for(int p:prices){
            minPrice=Math.min(p,minPrice);
             maxPrfit=Math.max(maxPrfit, p-minPrice);
        }

        System.out.println(maxPrfit);

    }
}
