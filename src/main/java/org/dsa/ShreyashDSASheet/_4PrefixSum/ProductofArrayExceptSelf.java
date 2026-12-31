package org.dsa.ShreyashDSASheet._4PrefixSum;
// https://leetcode.com/problems/product-of-array-except-self/description/
public class ProductofArrayExceptSelf {
    public static void main(String[] args) {

        int []nums = {1,2,3,4};
        int []result = productExceptSelf(nums);
        for (int i :  result)
            System.out.print(" "+i);
    }
    public static int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int ans[] = new int[n];
        int prodL = 1;
        int prodR = 1;

        for (int i=n-1;i>=0;i--) {
            ans[i] = prodR;
            prodR = prodR * nums[i];
        }
        for (int i=0;i<n;i++) {
            ans[i] = ans[i] * prodL;
            prodL = prodL * nums[i];
        }
        return ans;
    }
}
