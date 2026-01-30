package org.example.logical_problems;

public class palindrome {

    public static void main(String[] args){
        String input = "madam";
        String reversed = "";

        for(int i = input.length() - 1; i >= 0; i--){
            reversed +=  input.charAt(i);
        }
        if(input.equals(reversed)){
            System.out.println("It is a palindrome");
        } else {
            System.out.println("It is not a palindrome");
        }
    }
}
