package org.example.logical_problems;

public class LargestNumberInArray {

    public static void main(String[] args){
        int[] array = {3, 77, 66, 333};
        int max = array[0];

        for(int n : array){
            if(n > max)
                max = n;
        }
        System.out.println(max);
    }
}
