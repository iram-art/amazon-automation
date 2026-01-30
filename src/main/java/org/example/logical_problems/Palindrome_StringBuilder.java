package org.example.logical_problems;

public class Palindrome_StringBuilder {

    public static void main(String[] args){
        String input = "madam";
        String rev = new StringBuilder(input).reverse().toString();

        if(input.equals(rev)){
            System.out.println("palindrome");
        } else {
            System.out.println("not a palindrome");
        }
    }

}
