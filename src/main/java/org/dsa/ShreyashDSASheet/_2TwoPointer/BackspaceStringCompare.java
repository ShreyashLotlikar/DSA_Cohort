package org.dsa.ShreyashDSASheet._2TwoPointer;
// https://youtu.be/u6K3j3n3vbA
// https://leetcode.com/problems/backspace-string-compare/description/
public class BackspaceStringCompare {
    public static void main(String[] args) {

        String s = "ab#c", t = "ad#c";
        System.out.println(backspaceCompare(s, t));
    }
    public static boolean backspaceCompare(String s, String t) {

        int i = s.length() - 1, j = t.length() - 1;
        int skipS = 0, skipT = 0;
        while (i >= 0 || j >= 0) {
            //find next valid character S
            while (i >= 0) {
                if (s.charAt(i) == '#') {
                    skipS++;
                    i--;
                } else if (skipS > 0) {
                    skipS--;
                    i--;
                } else
                    break;
            }
            //find next valid character T
            while (j >= 0) {
                if (t.charAt(j) == '#') {
                    skipT++;
                    j--;
                } else if (skipT > 0) {
                    skipT--;
                    j--;
                } else
                    break;
            }
            // compare current valid characters
            if (i >= 0 && j >= 0) {
                if (s.charAt(i) != t.charAt(j)) return false;
            } else {
                // one string still has a character left, the other doesn't
                if (i >= 0 || j >= 0) return false;
            }
            i--;
            j--;
        }
        return true;
    }

}
