package org.dsa.ShreyashDSASheet._2TwoPointer;
// https://leetcode.com/problems/reverse-string/description/
public class ReverseString {
    public static void main(String[] args) {

        char []s = {'h','e','l','l','o'};
        reverseString(s);
        for (char str : s)
            System.out.print(" "+s);
    }
    public static void reverseString(char[] s) {
        int left = 0, right = s.length-1;
        while (left < right) {
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;
            left++;
            right--;
        }
    }
}
