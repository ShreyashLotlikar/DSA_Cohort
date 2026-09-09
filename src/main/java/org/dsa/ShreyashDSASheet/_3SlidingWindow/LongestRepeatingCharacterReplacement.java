package org.dsa.ShreyashDSASheet._3SlidingWindow;
// https://leetcode.com/problems/longest-repeating-character-replacement/description/
public class LongestRepeatingCharacterReplacement {
    public static void main(String[] args) {

    }
    public int characterReplacement(String s, int k) {
        //pravalika
        int []freq = new int[26]; //frequent of count
        int left = 0, maxFreq=0,maxLen=0;

        for (int right=0;right<s.length();right++) {
            char ch = s.charAt(right);
            freq[ch - 'A']++;
            maxFreq = Math.max(maxFreq, freq[ch-'A']);

            //Current window size
            //int windowSize = right - left + 1;

            //If replacement needed > k shrink window
            if ((right - left + 1) - maxFreq > k) {
                freq[s.charAt(left)-'A']--;
                left++;
            }

            //update the max length
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
}
