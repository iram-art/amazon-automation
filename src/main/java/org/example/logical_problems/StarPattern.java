package org.example.logical_problems;

public class StarPattern {

    public static void main(String[] args){
        int max = 5;
        for(int i = max; i >= 1; i--){
            for(int j = 1; j <= i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
