package org.example.logical_problems;

public class firstLetterCapital {
    public static void main(String[] args) {
        String input = "iram sabah syed";
        String[] words = input.split(" ");

        for (String word : words) {
            if (word.length() > 1) {
                System.out.print(
                        Character.toUpperCase(word.charAt(0)) + word.substring(1) + " "
                );
            }
        }
    }
}
