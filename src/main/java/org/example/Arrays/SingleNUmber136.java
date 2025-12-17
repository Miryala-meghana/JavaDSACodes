//Given a non-empty array of integers nums,
// every element appears twice except for one. Find that single one.
// i/p: 2 2 1 , o/p: 1

package org.example.Arrays;

import java.util.HashMap;
import java.util.Map;

public class SingleNUmber136
{
    public static void main(String[] args)
    {
        int[] nums={2,2,1};
        int result1=XorMethod(nums);
        int result2=UsingMap(nums);
        System.out.println("Using Xor : "+result1);
        System.out.println("Using Map : "+result2);
    }

    private static int UsingMap(int[] nums)
    {

        Map<Integer,Integer> fre=new HashMap<>();

        for(int num:nums)
        {
            fre.put(num,fre.getOrDefault(num,0)+1);
        }
        for (Map.Entry<Integer, Integer> entry : fre.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }

        return -1;
    }

    private static int XorMethod(int[] nums)
    {
         int result=0;
         for(int num:nums)
         {
             result=result^num;
         }
      return result;
     }

}


