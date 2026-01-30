package org.example.logical_problems;

import java.util.Arrays;

//to check if two strings are equal
public class Anagram {

    public static void main(String[] args){
        String firstString = "listen".toLowerCase();
        String secondString = "silent".toLowerCase();

        char[] array1 = firstString.toCharArray();
        char[] array2 = secondString.toCharArray();

        Arrays.sort(array1);
        Arrays.sort(array2);

        if(Arrays.equals(array1, array2)){
            System.out.println("It is anagram");
        } else {
            System.out.println("not an anagram");
        }
    }
}
