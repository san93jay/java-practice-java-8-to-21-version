package com.sanjay.practice.java15updates;

// It's a multi line String literals used to make writing and reading multi line text easier
// It's start and end with 3 double quotes(""")
// example-> String str="""
//                          Hello Sanjay
//                          how are you
//                       """;
// internally text blocks(""") is compiled into a regular String Object only
// Note-> After Opening delimiter (""") text or sentence are not allowed on the same line

public class TextBoxExample {
    public static void main(String[] args) {
      String str= """
                  Hello Java,
                  How are you?
                  """;
      System.out.println(str);
    }
}
