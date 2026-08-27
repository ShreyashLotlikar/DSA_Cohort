package org.dsa.ShreyashDSASheet._2TwoPointer;
// https://youtu.be/mcJBhWXel-Y?list=PLpIkg8OmuX-LtRw7om1-EV6aJMRKjbSSR
// https://leetcode.com/problems/maximum-width-ramp/
public class MaximumWidthRamp {
    public static void main(String[] args) {
        int []nums = {9,8,1,0,1,9,4,0,4,1};
        //System.out.println(maxWidthRampBruteForce(nums));
        System.out.println(maxWidthRamp(nums));
        //need to do || dry run
    }
    public static int maxWidthRamp(int[] nums) {
        int n = nums.length;

        // Create an array to store the maximum values from the right
        int[] maxRight = new int[n];
        maxRight[n - 1] = nums[n - 1];

        // Fill the maxRight array
        for (int i = n - 2; i >= 0; i--) {
            maxRight[i] = Math.max(maxRight[i + 1], nums[i]);
        }

        int ramp = 0;
        int i = 0;
        int j = 0;

        // Find the maximum width ramp
        while (j < n) {
            while (i < j && nums[i] > maxRight[j]) {
                i++;
            }
            ramp = Math.max(ramp, j - i);
            j++;
        }

        return ramp;
    }
    public static int maxWidthRampBruteForce(int[] nums) {
        int ramp = 0;
        int n = nums.length;
        for (int i=0;i<n;i++) {
            for (int j=i+1;j<n;j++) {
                if (nums[i] <= nums[j])
                {
                    ramp = Math.max(ramp, j-i);
                }
            }
        }
        return ramp;
    }
}
