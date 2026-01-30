package org.example.logical_problems;

import java.util.*;

public class ThreeSum {
    public static void main(String[] args){
        ThreeSum obj = new ThreeSum();
        int[] nums={-1,0,1,2,1,-2};
        List<List<Integer>> lists = obj.threeSumMethod(nums);
        for (List<Integer> n:lists){
            System.out.println(n);
        }

    }

    public List<List<Integer>> threeSumMethod(int[] nums){
        Set<List<Integer>> result=new HashSet<>();

        int n=nums.length;
        for (int i=0;i<n;i++){
            for (int j=i+1;j<n;j++){
                for (int k=j+1;k<n;k++){
                    if (nums[i]+nums[j]+nums[k]==0){
                        List<Integer> triplet = Arrays.asList(nums[i],nums[j],nums[k]);
                        Collections.sort(triplet);
                        result.add(triplet);
                    }
                }
            }
        }
        return new ArrayList<>(result);
    }
}
