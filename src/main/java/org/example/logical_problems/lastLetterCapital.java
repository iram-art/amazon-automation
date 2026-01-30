package org.example.logical_problems;

public class lastLetterCapital {

    public static void main(String[] args){
        String input = "IRAM SABAH SYED";
        String[] words = input.split(" ");

        for(String word: words){
            if(word.length() > 1){
                System.out.print(
                        word.substring(0, word.length() - 1).toLowerCase() +
                        Character.toUpperCase(word.charAt(word.length() - 1)) + " "
                );
            } else {
                System.out.print(word);
            }
        }
    }
}
