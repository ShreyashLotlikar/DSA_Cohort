package org.dsa.ShreyashDSASheet._3SlidingWindow;
// https://leetcode.com/problems/subarray-product-less-than-k/description/
public class SubarrayProductLessThanK {
    public static void main(String[] args) {
        int []nums = {10,5,2,6};
        int k = 100;
        System.out.println(numSubarrayProductLessThanK(nums,k));
    }
    public static int numSubarrayProductLessThanK(int[] nums, int k) {
        if (k <= 0) return 0;
        int product = 1, left = 0,count = 0;

        for (int right=0;right<nums.length;right++) {
            product = product * nums[right];
            while (product >= k){
                product /= nums[left];
                left++;
            }
            count += right - left + 1;
        }
        return count;
    }
}
