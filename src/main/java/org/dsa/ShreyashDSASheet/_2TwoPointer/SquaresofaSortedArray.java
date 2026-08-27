package org.dsa.ShreyashDSASheet._2TwoPointer;

public class SquaresofaSortedArray {
    public static void main(String[] args) {
        int []nums = {-4,-1,0,3,10};
        int []result = sortedSquares(nums);
        for (int i : result)
            System.out.print(" "+i);
    }
    public static int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int []result = new int[n];
        int left = 0, right = n - 1;
        int pos = n - 1;

        while (left <= right) {
            int leftSq = nums[left] * nums[left];
            int rightSq = nums[right] * nums[right];

            if (leftSq > rightSq) {
                result[pos] = leftSq;
                left++;
            } else {
                result[pos] = rightSq;
                right--;
            }
            pos--;
        }
        return result;
    }
}
