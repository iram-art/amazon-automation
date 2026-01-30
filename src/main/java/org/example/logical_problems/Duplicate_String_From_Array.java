package org.example.logical_problems;

import java.util.HashSet;
import java.util.Set;

//using HashSet
public class Duplicate_String_From_Array {

    public static void main(String[] args){
        String[] input = {"iram", "my", "name", "is", "is"};

        Set<String> store = new HashSet<>();

        for(String arr : input){
            store.add(arr);
        }

        System.out.println(store);
    }
}
