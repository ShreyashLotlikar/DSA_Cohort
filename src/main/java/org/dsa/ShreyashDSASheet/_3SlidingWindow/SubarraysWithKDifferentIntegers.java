package org.dsa.ShreyashDSASheet._3SlidingWindow;

import java.util.HashMap;
import java.util.Map;

// https://youtu.be/7wYGbV_LsX4
//https://leetcode.com/problems/subarrays-with-k-different-integers/description/
// similar code from claude
public class SubarraysWithKDifferentIntegers {
    public static void main(String[] args) {
        int []nums = {1,2,1,2,3};
        int k = 2;
        System.out.println(subarraysWithKDistinct(nums, k));
    }
    public static int subarraysWithKDistinct(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k - 1);
    }
    public static int atMost(int[] nums, int k) {
        if (k < 0) return 0;

        Map<Integer,Integer> freq = new HashMap<>();
        int windowStart = 0;
        int count = 0;
        for (int windowEnd=0;windowEnd<nums.length;windowEnd++) {
            freq.merge(nums[windowEnd],1,Integer::sum);

            while (freq.size() > k) {
                int leftVal = nums[windowStart];
                freq.put(leftVal, freq.get(leftVal)-1);
                if (freq.get(leftVal) == 0)
                    freq.remove(leftVal);
                windowStart++;
            }
            count += windowEnd - windowStart + 1;
        }
        return count;
    }
}
