package org.dsa.Practise;

import java.util.HashMap;

public class Aug19_20 {
    public static void main(String[] args) {
        int []nums = {2,7,11,15};
        int target = 9;
        int []result = twoSumSimple(nums, target);
        System.out.println(result[0]+"=="+result[1]);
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
