package org.dsa.Practise;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class aug24 {
    public static void main(String[] args) {

//        int []nums = {3,2,4};
//        int target = 6;
//        int []result = twoSum(nums,target);
//        System.out.println(result[0]+"=="+result[1]);

//        int []numbers = {2,3,4};
//        int target = 6;
//        int []result = twoSumII(numbers, target);
//        System.out.println(result[0]+"=="+result[1]);

//        int []nums = {1,1,2};
//        System.out.println(removeDuplicates(nums));

//        String s = "A man, a plaan, a canal: Panama";
//        System.out.println(isPalindrome(s));

//        int []nums = {0,1,0,3,12};
//        moveZeroes(nums);
//        for (int i : nums)
//            System.out.print(" "+i);

//        int []nums = {2,0,2,1,1,0};
//        sortColors(nums);
//        for (int i : nums)
//            System.out.print(" "+i);

//        char []s = {'h','e','l','l','o'};
//        reverseString(s);
//        for (char c : s)
//            System.out.print(" "+c);

//        String s = "abca";
//        System.out.println(validPalindromeII(s));

//        System.out.println(reverseVowels("IceCreAm"));

//        System.out.println(reverseWords("the sky is blue"));

//        int []nums = {3,5,4,2,4,6};
//        System.out.println(minPairSum(nums));

        System.out.println(minimumLength( "aabccabba"));
    }
    public static int minimumLength(String s) {
        int left = 0, right = s.length()-1;
        while (left < right && s.charAt(left) == s.charAt(right)) {
            char c = s.charAt(left);
            while (left < right && s.charAt(left) == c) left++;
            while (right >= left && s.charAt(right) == c) right--;
        }
        return right - left + 1;
    }
    public static int minPairSum(int[] nums) {
        Arrays.sort(nums);
        int result = 0, left = 0,right=nums.length-1,sum = 0;
        while (left < right) {
            sum = nums[left] + nums[right];
            result = Math.max(sum, result);
            left++;
            right--;
        }
        return result;
    }
    public static String reverseWords(String s) {
        String []strs = s.trim().split("\\s+");
        StringBuilder result = new StringBuilder();
        for (int i=strs.length-1;i>=0;i--) {
            result.append(strs[i]);
            if (i!=0)
                result.append(" ");
        }
        return result.toString();
    }
    public static String reverseVowels(String s) {
        char []chars = s.toCharArray();
        int left = 0, right = chars.length-1;
        String vowels = "aeiouAEIOU";

        while (left < right) {
            if (vowels.indexOf(chars[left]) == -1)
                left++;
            else if (vowels.indexOf(chars[right]) == -1)
                right--;
            else {
                char temp = chars[left];
                chars[left] = chars[right];
                chars[right] = temp;
                left++;
                right--;
            }
        }
        return new String(chars);
    }
    public static boolean validPalindromeII(String s) {
        int start = 0, end = s.length()-1;
        while (start < end) {
            if (s.charAt(start) != s.charAt(end))
                return isPalindromeChk(s, start+1, end) ||
                        isPalindromeChk(s, start, end+1);
            start++;
            end--;
        }
        return true;
    }
    private static boolean isPalindromeChk(String s, int start, int end) {
        while (start < end) {
            if (s.charAt(start) != s.charAt(end))
                return false;
            start++;
            end--;
        }
        return true;
    }
    public static void reverseString(char[] s) {
        int left = 0, right = s.length-1;
        while (left < right){
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;
            left ++;
            right --;
        }
    }
    public static void sortColors(int[] arr) {
        int start = 0, mid = 0, end = arr.length-1;
        while (mid <= end) {
            switch (arr[mid]) {
                case 0:
                    swapNum(arr, start, mid);
                    start++;
                    mid++;
                    break;
                case 1:
                    mid++;
                    break;
                case 2:
                    swapNum(arr, mid, end);
                    end--;
                    break;
            }
        }
    }
    private static void swapNum(int[] arr, int pos1, int pos2) {
        int temp = arr[pos1];
        arr[pos1] = arr[pos2];
        arr[pos2] = temp;
    }
    public static void moveZeroes(int[] nums) {
        int left = 0;
        for (int right = 0;right < nums.length;right++) {
            if (nums[right] != 0) {
                int temp = nums[right];
                nums[right] = nums[left];
                nums[left] = temp;
                left++;
            }
        }
    }
    public static boolean isPalindrome(String s) {
        if (s.isEmpty()) return false;
        int start = 0, end = s.length()-1;
        while (start < end) {
            char currFirst = s.charAt(start);
            char currLast = s.charAt(end);
            if (!Character.isLetterOrDigit(currFirst))
                start++;
            else if (!Character.isLetterOrDigit(currLast))
                end--;
            else {
                if (Character.toLowerCase(currFirst) != Character.toLowerCase(currLast))
                    return false;
                start++;
                end--;
            }
        }
        return true;
    }
    public static int removeDuplicates(int []nums) {
        int n = nums.length;
        int left = 0, right = 1;
        while (right < n) {
            if (nums[left] != nums[right]) {
                left++;
                nums[left] = nums[right];
            }
            right++;
        }
        return left + 1;
    }
    public static int[] twoSumII(int []nums, int target){
       int left = 0, right = nums.length-1;
       while (left < right) {
           int sum = nums[left] + nums[right];
           if (sum == target)
               return new int[] {left+1, right+1};
           else if (sum < target)
               left++;
           else
               right--;
       }
        return new int[]{-1,-1};
    }
    public static int[] twoSum(int []nums, int target) {
        Map<Integer,Integer> map = new HashMap<>();
        for (int i=0;i<nums.length;i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                return new int[] {map.get(complement), i};
            } else {
                map.put(nums[i],i);
            }
        }
        return new int[] {};
    }
}
