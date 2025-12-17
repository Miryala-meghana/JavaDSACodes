package org.example.Arrays;

import java.util.HashMap;
import java.util.Map;

public class MajorityElement169 {
    public static void main(String[] args)
    {
        int[] nums={3,2,3};
        int[] nums1={2,2,1,1,1,2,2};
        int result=majorityElementUsingMap(nums);
        int result1=majorityElementUsingMap(nums1);
        System.out.println("the majority of the ele in the given array : "+result);
        System.out.println("the majority of the ele in the given array : "+result1);
    }

    private static int majorityElementUsingMap(int[] nums) {
        Map<Integer,Integer> freq=new HashMap<>();
        for(int num:nums)
        {
            freq.put(num,freq.getOrDefault(num,0)+1);
        }
        int maxvalue=0;
        for(int fre:freq.values())
        {
            if(fre>maxvalue);
            { maxvalue=fre;}
        }
        for(Map.Entry<Integer,Integer> entry:freq.entrySet())
        {
            if(entry.getValue()==maxvalue)
            {
                return entry.getKey();
            }
        }
        return -1;
    }
}
