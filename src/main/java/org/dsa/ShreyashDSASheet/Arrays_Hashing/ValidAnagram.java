package org.dsa.ShreyashDSASheet.Arrays_Hashing;

import java.util.Arrays;
import java.util.HashMap;

// https://leetcode.com/problems/valid-anagram/description/
public class ValidAnagram {
    public static void main(String[] args) {
        System.out.println(isAnagram("anagram","nagaram"));
        System.out.println(isAnagramHasMap("anagram","nagaram"));
    }
    public static boolean isAnagram(String s, String t) {
        int n1 = s.length();
        int n2 = t.length();

        if (n1 != n2)
            return false;

        char []arr1 = s.toCharArray();
        char []arr2 = s.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        for (int i=0;i<s.length();i++) {
            if (arr1[i] != arr2[i])
                return false;
        }
        return true;
    }
    public static boolean isAnagramHasMap(String s, String t) {
        if (s.length() != t.length())
            return false;

        HashMap<Character,Integer> countS = new HashMap<>();
        HashMap<Character,Integer> countT = new HashMap<>();
        for (int i=0;i<s.length();i++) {
            countS.put(s.charAt(i), countS.getOrDefault(s.charAt(i),0)+1);
            countT.put(t.charAt(i), countT.getOrDefault(t.charAt(i),0)+1);
        }
        return countS.equals(countT);
    }
}
