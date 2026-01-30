package org.example.logical_problems;

public class firstLetterCapitalAfterReversingAString {

    public static void main(String[] args){
        String input = "this is a test";
        String reverse = "";

        for (int i = input.length() - 1; i >= 0; i--){
            reverse += input.charAt(i);
        }

        reverse = Character.toUpperCase(reverse.charAt(0)) + reverse.substring(1);

        System.out.println(reverse);
    }
}
