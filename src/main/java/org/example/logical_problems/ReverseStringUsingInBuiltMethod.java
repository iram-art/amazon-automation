package org.example.logical_problems;

public class ReverseStringUsingInBuiltMethod {

    public static void main(String[] args){
        String input = "iram";

        String reverse = new StringBuilder(input).reverse().toString();

        System.out.println(reverse);
    }
}
