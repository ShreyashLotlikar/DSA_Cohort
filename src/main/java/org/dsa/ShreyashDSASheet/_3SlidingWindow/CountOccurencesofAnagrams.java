package org.dsa.ShreyashDSASheet._3SlidingWindow;

import java.lang.reflect.Array;
import java.util.Arrays;

// https://www.geeksforgeeks.org/problems/count-occurences-of-anagrams5839/1
// https://youtu.be/mrUBUWb23hk?list=PLpIkg8OmuX-J2Ivo9YdY7bRDstPPTVGvN
public class CountOccurencesofAnagrams {
    public static void main(String[] args) {

        String txt = "forxxorfxdofr", pat = "for";
        System.out.println(search(pat, txt));
    }
    static int search(String pat, String txt) {
        // code here
        int k = pat.length();
        int []count = new int[26];
        Arrays.fill(count, 0);
        
        for (char ch : pat.toCharArray()) {
            count[ch - 'a'] ++;
        }
        int i =0, j = 0;
        int n = txt.length();
        int result = 0;
        while (j < n) {
            int idx = txt.charAt(j) - 'a';
            count[idx]--;
            
            if (j - i + 1 == k) {
                if (allZero(count))
                    result++;
                
                count[txt.charAt(i)-'a']++;
                i++;
            }
            j++;
        }
        return result;
    }

    static boolean allZero(int[] count) {
        for (int num : count) {
            if(num != 0) {
                return false;
            }
        }
        return true;
    }
}
