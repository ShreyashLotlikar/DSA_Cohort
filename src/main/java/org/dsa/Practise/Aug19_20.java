package org.dsa.Practise;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class Aug19_20 {
    public static void main(String[] args) {
//        int []nums = {2,7,11,15};
//        int target = 9;
//        int []result = twoSumSimple(nums, target);
//        System.out.println(result[0]+"=="+result[1]);

//        System.out.println(lengthOfLongestSubString("bbbbb"));
        int []nums = {0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1};
        int k = 3;
        System.out.println(longestOnes(nums,k));
    }
    public static int longestOnes(int[] nums, int k) {
        int left = 0, right = 0,zeroCount = 0,len=0;
        while (right < nums.length){
            if (nums[right] == 0)
                zeroCount++;

            while (left <= right && zeroCount > k) {
                if (nums[left] == 0)
                    zeroCount--;
                left++;
            }
            len = Math.max(len, right-left+1);
            right++;
        }
        return len;
    }
    public static int lengthOfLongestSubString(String s) {
        Set<Character> set = new HashSet<>();
        int left = 0, right = 0, len = 0;
        while (right < s.length()) {
            char currentChar = s.charAt(right);
            if (set.contains(currentChar)){
                while (left<right && set.contains(currentChar)) {
                    set.remove(s.charAt(left));
                    left++;
                }
            }
            set.add(currentChar);
            len = Math.max(len, right-left+1);
            right++;
        }
        return len;
    }
    public static int[] twoSum(int []nums, int target){
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int i=0;i<nums.length;i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            } else
                map.put(nums[i], i);
        }
        return new int[]{};
    }
    public static int[] twoSumSimple(int []nums, int target) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int i=0;i<nums.length;i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement))
                return new int[]{map.get(complement), i};
            else
                map.put(nums[i], i);
        }
        return new int[]{};
    }
}
