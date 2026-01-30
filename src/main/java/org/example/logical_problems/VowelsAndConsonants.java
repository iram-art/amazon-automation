package org.example.logical_problems;

public class VowelsAndConsonants {
    public static void main(String[] args){
        String input = "MY name is Iram".toLowerCase();
        int vowels = 0;
        int consonants = 0;

        for(char ch: input.toCharArray()){
            if(ch >= 'a' && ch <= 'z'){
                if("aeiou".indexOf(ch) != - 1){
                    vowels++;
                } else {
                    consonants++;
                }
            }

        }

        System.out.println(vowels);
        System.out.println(consonants);
    }


}
