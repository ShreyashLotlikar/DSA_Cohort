package org.dsa.ShreyashDSASheet._3SlidingWindow;

import java.util.HashSet;
import java.util.Set;

// https://leetcode.com/problems/contains-duplicate-ii/description/
// https://youtu.be/AyiGBwFlMb8?list=PLpIkg8OmuX-J2Ivo9YdY7bRDstPPTVGvN
public class ContainsDuplicateII {
    public static void main(String[] args) {

        int []nums = {1,2,3,1};
        int k = 3;
        System.out.println(containsNearbyDuplicate(nums, k));
    }

    public static boolean containsNearbyDuplicate(int[] nums, int k) {
        /*
        1. abs(i-j) <= k ->if no ,shrink
        2. check set
        */
        int n = nums.length;
        Set<Integer> set = new HashSet<>();
        int i=0,j=0;
        while (j < n) {
            //step 1
            if (Math.abs(i-j) > k){
                set.remove(nums[i]);
                i++;
            }
            // past we hv seen nums[j]
            if (set.contains(nums[j]))
                return true;

            set.add(nums[j]);
            j++;
        }
        return false;
    }
}
