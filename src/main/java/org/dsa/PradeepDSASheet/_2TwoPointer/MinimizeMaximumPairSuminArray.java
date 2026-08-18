package org.dsa.PradeepDSASheet._2TwoPointer;

import java.util.Arrays;
import java.util.Map;
//https://leetcode.com/problems/minimize-maximum-pair-sum-in-array/description/
public class MinimizeMaximumPairSuminArray {
    public static void main(String[] args) {
        int []nums = {3,5,4,2,4,6};
        System.out.println(minPairSum(nums));
    }
    public static int minPairSum(int[] nums) {
        Arrays.sort(nums);
        int result = 0, i = 0, j = nums.length-1,sum = 0;
        while (i < j) {
            sum = nums[i] + nums[j];
            result = Math.max(result, sum);
            i++;
            j--;
        }
        return result;
    }
}
