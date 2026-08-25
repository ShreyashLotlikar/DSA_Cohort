package org.dsa.journeywithpravallika.Day1_10;
// https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/description/
public class TwoSumSortedArray {
    public static void main(String[] args) {

        int []nums = {1,2,3,4,5,6,7,8,9};
        int []result = twoSumSorted(nums,11);
        System.out.println(result[0]+"=="+result[1]);
    }
    public static int[] twoSumSorted(int[] numbers, int target) {
        int left = 0, right = numbers.length-1;
        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum == target)
                return new int[]{left+1, right+1};
            else if(sum < target)
                left++;
            else
                right--;
        }
        return new int[]{-1,-1};
    }
}
