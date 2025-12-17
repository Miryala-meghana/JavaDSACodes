//66. Plus One
//You are given a large integer represented as an integer array digits, where each digits[i] is the ith digit of the integer. The digits are ordered from most significant to least significant in left-to-right order. The large integer does not contain any leading 0's.
//Increment the large integer by one and return the resulting array of digits.

package org.example.Arrays;


import java.util.Arrays;

public class ArrayPlusOne {
    public static void main(String[] args) {
        Solution obj=new Solution();
        int array[]={4,3,2,1};
        int array1[]={4,3,2,9};
        int array2[]={9};
        int array3[]={9,9};
        int result[]=obj.plusOne(array);
        int result1[]=obj.plusOne(array1);
        int result2[]=obj.plusOne(array2);
        int result3[]=obj.plusOne(array3);
        System.out.println(Arrays.toString(result));
        System.out.println(Arrays.toString(result1));
        System.out.println(Arrays.toString(result2));
        System.out.println(Arrays.toString(result3));
    }
}
class Solution {
    public int[] plusOne(int[] digits) {
        int sum=0;
        for(int i=digits.length-1;i>=0;i--)
        {
            if(digits[i]<9)   //we are adding 1 at the end,if the number is lessthan  9 add 1.
            {
                digits[i]++;
                return digits;
            }

            else
            {
                digits[i]=0;  //if digit is 9 then last digit will be 0 again the if loop will run and adds 1 at i-1 th digit

            }
        }

        //if the digit is only 9 or 9 at digit[1] then we must increase the space and add one extra digit there
        int[] result=new int[digits.length+1];
        result[0]=1;

        return result;
    }
}