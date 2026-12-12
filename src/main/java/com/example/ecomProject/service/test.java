package com.example.ecomProject.service;

public class test {


    public static void swap(int[] nums, int l, int r)
    {
        int temp=nums[l];
        nums[l]=nums[r];
        nums[r]=temp;
    }
    public static void main(String[] args) {
        int[] nums = {2, 0, 2, 1, 1, 0};

        int l=0,r=nums.length-1;



        while(l<=r)
        {
            if(nums[r]==0)
            {
                swap(nums,l,r);
                l++;
            } else if (nums[l]==2) {
                swap(nums,l,r);
                r--;
            }

        }

        for(int i=0;i< nums.length;i++)
            System.out.println(nums[i]);

    }
}

