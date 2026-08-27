package org.dsa.ShreyashDSASheet._2TwoPointer;
// https://leetcode.com/problems/valid-palindrome-ii/
public class ValidPalindromeII {
    public static void main(String[] args) {

        System.out.println(validPalindromeTwo("abca"));
    }
    public static boolean validPalindromeTwo(String s) {
        int start = 0, end = s.length()-1;
        while (start < end) {
            if(s.charAt(start) != s.charAt(end)) {
                return isPalindromeChk(s, start+1, end) ||
                        isPalindromeChk(s, start, end-1);
            }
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
}
