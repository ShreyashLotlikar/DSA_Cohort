package org.dsa.ShreyashDSASheet.Arrays_Hashing;

import java.util.*;

// https://leetcode.com/problems/group-anagrams/description/
public class GroupAnagrams {
    public static void main(String[] args) {

        System.out.println(groupAnagramsSorting(new String[]{"eat","tea","tan","ate","nat","bat"}));
        System.out.println(groupAnagramsHashmap(new String[]{"eat","tea","tan","ate","nat","bat"}));

    }
    public static List<List<String>> groupAnagramsHashmap(String[] strs) {
        Map<String, List<String>> res = new HashMap<>();
        for (String s : strs) {
            int []count = new int[26];
            for (char c : s.toCharArray())
                count[c - 'a']++;

            String key = Arrays.toString(count);
            res.putIfAbsent(key, new ArrayList<>());
            res.get(key).add(s);
        }
        return new ArrayList<>(res.values());
    }
    public static List<List<String>> groupAnagramsSorting(String[] strs) {
        // using the sorting
        Map<String, List<String>> res = new HashMap<>();
        for (String s : strs) {
            char[] charArray = s.toCharArray();
            Arrays.sort(charArray);
            String sortedS = new String(charArray);
            res.putIfAbsent(sortedS, new ArrayList<>());
            res.get(sortedS).add(s);
        }
        return new ArrayList<>(res.values());
     }
}
