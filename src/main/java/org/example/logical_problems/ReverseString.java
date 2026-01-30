package org.example.logical_problems;

public class ReverseString {
    public static void main(String[] args){
        String original = "Iramsabah";
        String reversed = "";

        for (int i = original.length() - 1; i >= 0; i--){
            reversed = reversed + original.charAt(i);
        }

        System.out.print("reversed string:" + reversed);
    }
}
