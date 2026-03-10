package com.sanjay.practice.collections;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class BookForComparable implements Comparable<BookForComparable>{
    private String bookName;
    private int price;

    public BookForComparable(String bookName, int price) {
        this.bookName=bookName;
        this.price=price;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    @Override
    public int compareTo(BookForComparable o) {
        return this.getBookName().compareTo(o.getBookName());
    }
}
