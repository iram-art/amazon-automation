package org.example.logical_problems;

import java.sql.Array;
import java.util.Arrays;

//shift array to 2 index
public class RotateArrayBy2 {

    public static void main(String[] args){
        int[] array = {1,2,3,4,5};
        int k = 2;

        int n = array.length;

        int[] rotated = new int[n];

        for(int i = 0; i < n ; i++){
           rotated[(i + k) % n] = array[i];
        }
        System.out.println(Arrays.toString(rotated));
    }
}
