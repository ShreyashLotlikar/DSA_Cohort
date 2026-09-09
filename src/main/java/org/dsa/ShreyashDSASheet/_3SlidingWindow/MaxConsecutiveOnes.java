package org.dsa.ShreyashDSASheet._3SlidingWindow;
// https://leetcode.com/problems/max-consecutive-ones/description/
public class MaxConsecutiveOnes {
    public static void main(String[] args) {

        int []nums = {1,0,1,1,0,1};
        System.out.println(findMaxConsecutiveOnes(nums));
    }
    public static int findMaxConsecutiveOnes(int[] nums) {
        int count = 0, maxCount = 0;
        for (int i=0;i<nums.length;i++){
            if (nums[i] == 1)
                count++;
            else
                count = 0;
            if (count > maxCount)
                maxCount = count;
        }
        return maxCount;
    }
}
