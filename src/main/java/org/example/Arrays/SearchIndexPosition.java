//35.Given a sorted array of distinct integers and a target value, return the index if the target is found. If not, return the index where it would be if it were inserted in order.
//
//You must write an algorithm with O(log n) runtime complexity.
//
//
//
//Example 1:
//
//Input: nums = [1,3,5,6], target = 5
//Output: 2

package org.example.Arrays;

public class SearchIndexPosition {
    public static void main(String[] args) {
        int[] nums1 ={1,3,5,6};
        int[] nums2={2,1,3};
        int target=5;
        int result1=brutforceMethod(nums1,target);
        int result2=binarySearchMethod(nums2,target);

        System.out.println("index of search element:"+result1);
        System.out.println("index of search element using binary search:"+result2);
    }

    static int binarySearchMethod(int[] nums2, int target) {
        int left=0;
        int right=nums2.length-1;
        int mid=0;
        while(left<=right)
        {
            mid=(right+left)/2;

            if(nums2[mid]==target)
                return mid;
            else if(target<nums2[mid])
                right=mid-1;
            else
                left=mid+1;
        }

        return left;
    }


     static int brutforceMethod(int[] nums1, int target) {
        int n=nums1.length;

        for(int i=0;i<n;i++)
        {
            if(nums1[i]==target)
                return i;
        }
        for(int i=0;i<n;i++)
        {
            if(target<nums1[i])
            {
                return i;
            }
        }
        int i=n;
        return i;
    }
}

