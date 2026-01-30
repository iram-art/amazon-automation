package org.example.logical_problems;

public class SmallestNumberInArray {
    public static void main(String[] args){
        int[] array = {1, 5, 9, 77, 888, 20};
        int min = array[0];

        for(int n : array){
            if(n <= min)
                min = n;
        }
        System.out.println(min);
    }
}
