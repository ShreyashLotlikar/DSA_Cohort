package org.dsa.Practise;

public class TwoPointer {
    public static void main(String[] args) {
//        System.out.println(isPalindrome("A man, a plan, a canal: Panama"));
//        System.out.println(isPalindrome("race a car"));
//        System.out.println(isPalindrome(" "));

//        int []num = {2,7,11,15};
//        int target = 9;
//        int []result = twoSum(num, target);
//        System.out.println(result[0]+"=="+result[1]);

        // moves zeroes
//        int []nums = {0,1,0,3,12};
//        moveZeroes(nums);
//        for (int i : nums)
//            System.out.print(" " +i);

        //sort colors
//        int []nums = {2,0,2,1,1,0};
//        sortColors(nums);
//        for (int i : nums)
//            System.out.print(" "+i);

//        char []s = {'h','e','l','l','o'};
//        reverseString(s);
//        for (char c : s)
//            System.out.print(" "+c);

        //System.out.println(isPalindrome1("A man, a plan, a canal: Panama"));
        // validPalindromeII
        //System.out.println(validPalindromeII("aba"));
        //System.out.println(validPalindromeII("abca"));

       // System.out.println(reverseVowels("IceCreAm"));
        //System.out.println(reverseVowels("leetcode"));

        //removeDuplicates
//        int []nums = {1,1,2};
//        System.out.println(removeDuplicates(nums));

        System.out.println(reverseWords("My name is shreyash"));

    }
    public static String reverseWords(String s) {
        String []strs = s.trim().split("\\s+");

        StringBuilder result = new StringBuilder();
        for (int i= strs.length-1;i>=0;i--) {
            result.append(strs[i]);
            if (i != 0)
                result.append(" ");
        }
        return result.toString();
    }
    public static int removeDuplicates(int[] nums) {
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
    public static String reverseVowels(String s) {
        int left = 0, right = s.length() - 1;
        char []chars = s.toCharArray();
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
        int start = 0;
        int end = s.length()-1;
        while (start < end) {
            if (s.charAt(start) != s.charAt(end))
                return validPalindromeIICheck(s,start+1, end) ||
                        validPalindromeIICheck(s, start, end-1);
            start++;
            end--;
        }
        return true;
    }
    public static boolean validPalindromeIICheck(String s,int start,int end) {
        while (start < end) {
            if (s.charAt(start) != s.charAt(end))
                return false;
            start++;
            end--;
        }
        return true;
    }
    public static boolean isPalindrome1(String s) {
        if (s.isEmpty()) return false;

        int start = 0;
        int end = s.length()-1;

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
    public static void reverseString(char[] s) {
        int left = 0, right = s.length-1;
        while (left < right) {
            char temp = s[right];
            s[right] = s[left];
            s[left] = temp;
            left++;
            right--;
        }
    }
    public static void sortColors(int[] arr) {
        int start = 0, mid = 0;
        int end = arr.length - 1;
        while (mid < end) {
            switch (arr[mid]) {
                case 0:
                    swapNumber(arr,start, mid);
                    start++;
                    mid++;
                    break;
                case 1:
                    mid++;
                    break;
                case 2:
                    swapNumber(arr,mid,end);
                    end--;
                    break;
            }
        }
    }
    public static void swapNumber(int []arr,int left,int right) {
        int temp = arr[right];
        arr[right] = arr[left];
        arr[left] = temp;
    }
    public static void moveZeroes(int[] nums) {
        int left = 0;
        for (int right=0;right<nums.length;right++) {
            if (nums[right] != 0) {
                int temp = nums[right];
                nums[right] = nums[left];
                nums[left] = temp;
                left++;
            }
        }
    }
    public static int[] twoSum(int[] numbers, int target) {
        int left = 0, right = numbers.length-1;
        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum == target)
                return new int[]{left+1, right+1};
            else if (sum < target)
                left++;
            else
                right--;
        }
        return new int[]{-1,-1};
    }
    public static boolean isPalindrome(String s) {
        if (s.isEmpty()) return false;

        int start = 0;
        int end = s.length()-1;
        while (start < end) {
            char currFirst = s.charAt(start);
            char currLast = s.charAt(end);
            if (!Character.isLetterOrDigit(currFirst))
                start++;
            else if (!Character.isLetterOrDigit(currLast))
                end--;
            else {
                if (Character.toLowerCase(start) != Character.toLowerCase(end))
                    return true;
                start++;
                end--;
            }
        }
        return true;
    }
}
