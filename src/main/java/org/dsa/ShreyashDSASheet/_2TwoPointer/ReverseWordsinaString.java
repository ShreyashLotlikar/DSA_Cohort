package org.dsa.ShreyashDSASheet._2TwoPointer;
// https://leetcode.com/problems/reverse-words-in-a-string/description/
public class ReverseWordsinaString {
    public static void main(String[] args) {

        System.out.println(reverseWords("the sky is blue"));
        System.out.println(reverseWords("  hello world  "));
        System.out.println(reverseWords("a good   example"));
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
}
