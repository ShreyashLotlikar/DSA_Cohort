package org.dsa.ShreyashDSASheet._3SlidingWindow;

import java.util.HashMap;
import java.util.Map;

// https://www.geeksforgeeks.org/problems/longest-k-unique-characters-substring0853/1
// https://youtu.be/teM9ZsVRQyc
public class LongestSubstringwithKUniques {
    public static void main(String[] args) {
        String s = "aabacbebebe";
        int k = 3;
        System.out.println(longestKSubstr(s, k));
    }
    public static int longestKSubstr(String s, int k) {
        // code here
        Map<Character,Integer> freq = new HashMap<>();
        int windowStart = 0;
        int maxLen = -1;

        for (int windowEnd=0;windowEnd<s.length();windowEnd++) {
            char c = s.charAt(windowEnd);
            freq.merge(c, 1, Integer::sum);

            //Shrink while we have more than k distanct characters
            while (freq.size() > k) {
                char leftChar = s.charAt(windowStart);
                freq.put(leftChar,freq.get(leftChar)-1);
                if (freq.get(leftChar) == 0)
                    freq.remove(leftChar);
                windowStart++;
            }
            //update maxLen when we have exactly k distinct
            if (freq.size() == k)
                maxLen = Math.max(maxLen, windowEnd-windowStart+1);
        }
        return maxLen;
    }
}
