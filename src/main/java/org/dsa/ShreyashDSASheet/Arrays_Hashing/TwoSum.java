package org.dsa.ShreyashDSASheet.Arrays_Hashing;

import java.util.HashMap;

// https://leetcode.com/problems/two-sum/description/
public class TwoSum {
    public static void main(String[] args) {

        int []nums = {2,7,11,15};
        int target = 9;
        int []result = twoSum(nums, target);
        System.out.println(result[0]+"===="+result[1]);
    }
    public static int[] twoSum(int[] nums, int target) {
        int []ans = new int[2];
        ans[0] = ans[1] = -1;

        HashMap<Integer,Integer> mpp = new HashMap<>();
        for (int i=0;i<nums.length;i++) {
            int num = nums[i];
            int moreNeeded = target - num;
            if (mpp.containsKey(moreNeeded)) {
                ans[0] = mpp.get(moreNeeded);
                ans[1] = i;
                return ans;
            }
            mpp.put(nums[i], i);
        }
        return ans;
    }
}
