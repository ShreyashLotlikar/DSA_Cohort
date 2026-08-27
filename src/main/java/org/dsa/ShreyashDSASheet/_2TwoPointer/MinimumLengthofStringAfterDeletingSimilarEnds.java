package org.dsa.ShreyashDSASheet._2TwoPointer;
// https://youtu.be/skEofEGj46Y?list=PLpIkg8OmuX-LtRw7om1-EV6aJMRKjbSSR
//https://leetcode.com/problems/minimum-length-of-string-after-deleting-similar-ends/submissions/2110524783/
public class MinimumLengthofStringAfterDeletingSimilarEnds {
    public static void main(String[] args) {

    }
    public static int minimumLength(String s) {
        int left = 0,right = s.length()-1;
        while (left < right && s.charAt(left) == s.charAt(right)) {
            char c = s.charAt(left);
            while (left < right && s.charAt(left) == c)
                left++;
            while (right >= left && s.charAt(right) == c)
                left--;
        }
        return  right - left + 1;
    }
}
