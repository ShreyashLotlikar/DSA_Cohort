package org.dsa.ShreyashDSASheet._2TwoPointer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// https://leetcode.com/problems/3sum/
public class threeSum {
    public static void main(String[] args) {

        int []nums = {-1,0,1,2,-1,-4};
        List<List<Integer>> result = threeSumLeftRight(nums);
        System.out.println(result);
    }
    public static List<List<Integer>> threeSumLeftRight(int[] nums) {
        // using left and right;
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);

        int n = nums.length;

        for (int i=0;i<n-2;i++){
            if (i > 0 && nums[i] == nums[i-1]) continue;

            int left = i+1, right = n-1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum < 0)
                    left++;
                else if (sum > 0)
                    right--;
                else{
                    res.add(Arrays.asList(nums[i],nums[left],nums[right]));
                    //duplicate removal
                    while (left < right && nums[left] == nums[left+1]) left++;
                    while (left < right && nums[right] == nums[right-1]) right--;
                    left++;
                    right--;
                }
            }
        }
        return res;
    }
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        // once the array is sorted
        // [-4,-1,-1,0,1,2]
        //           i,j   k
        List<List<Integer>> ans = new ArrayList<>();
        for (int i=0;i<nums.length-2;i++) {
            if (i > 0 && nums[i] == nums[i-1]) continue;

            int j = i + 1;
            int k = nums.length - 1;
            while (j < k){
                 int total = nums[i]+nums[j]+nums[k];
                 if (total == 0) {
                    ans.add(Arrays.asList(nums[i],nums[j],nums[k]));
                    while (j < k && nums[j] == nums[j+1]) j++;
                    while (j < k && nums[k] == nums[k-1]) k++;
                    j++;
                    k--;
                 } else if (total < 0) {
                     j++;
                 } else {
                     k--;
                 }
            }
        }
        return ans;
    }
}
