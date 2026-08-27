package org.dsa.ShreyashDSASheet._2TwoPointer;

import java.util.Arrays;

// https://leetcode.com/problems/number-of-subsequences-that-satisfy-the-given-sum-condition/description/
// https://www.youtube.com/watch?v=J6tGPJmCXG4
public class NumberofSubsequencesThatSatisfytheGivenSumCondition {
    public static void main(String[] args) {
        int []nums = {2,3,3,4,6,7};
        int target = 12;
        System.out.println(numSubseq(nums, target));
    }
    // working in leetcode
    public static int numSubseq(int[] nums, int target) {
        int MOD = 1_000_000_007;
        Arrays.sort(nums);
        int n = nums.length;

        // Precompute powers of 2 up to n, since we may need 2^(count-1)
        int[] pow2 = new int[n];
        pow2[0] = 1;
        for (int i = 1; i < n; i++) {
            pow2[i] = (pow2[i - 1] * 2) % MOD;
        }

        int left = 0, right = n - 1;
        long count = 0;

        while (left <= right) {
            if (nums[left] + nums[right] > target) {
                right--;
            } else {
                // nums[left] is the minimum of a valid subsequence;
                // every subset of the elements strictly between left and right
                // (there are right-left of them) can be combined with nums[left]
                count = (count + pow2[right - left]) % MOD;
                left++;
            }
        }

        return (int) count;
    }
}
