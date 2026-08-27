package org.dsa.ShreyashDSASheet._2TwoPointer;

// https://leetcode.com/problems/longest-balanced-substring-i/description/
// https://youtu.be/tEUJZkSgxuA?list=PLpIkg8OmuX-LtRw7om1-EV6aJMRKjbSSR
public class LongestBalancedSubstringI {
    public static void main(String[] args) {

        System.out.println(longestBalanced("zzabccy"));
    }
    public static int longestBalanced(String s) {
        int n = s.length();
        int maxL = 0;

        for (int i=0;i<n;i++) {
            int []freq = new int[26];

            for (int j=i;j<n;j++) {
                freq[s.charAt(j) - 'a']++;

                if (checkBalance(freq))
                    maxL = Math.max(maxL, j-i+1);
            }
        }
        return maxL;
    }
    private static boolean checkBalance(int[] freq) {
        int common = 0;

        for (int f : freq) {
            if (f == 0) continue;

            if (common == 0)
                common = f;
            else if (f != common)
                return false;
        }
        return true;
    }
}
