package org.example.logical_problems;

import java.util.HashMap;

public class DuplicateCharacter {

    public static void main(String[] args){
        String input = "Automation";
        HashMap<Character, Integer> store = new HashMap<>();

        for(int i = 0; i <= input.length() - 1; i++){
            char c = input.charAt(i);
            store.put(c, store.getOrDefault(c, 0) + 1);
        }

        System.out.println("Duplicate characters in \""+ input + "\":");

        for(char c : store.keySet()){
            if(store.get(c) > 1){
                System.out.println(c);
            }
        }
    }
}
