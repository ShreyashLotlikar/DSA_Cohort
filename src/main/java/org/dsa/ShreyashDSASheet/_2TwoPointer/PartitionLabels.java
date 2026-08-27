package org.dsa.ShreyashDSASheet._2TwoPointer;

import java.util.ArrayList;
import java.util.List;
// https://youtu.be/c11UizbJYZU?list=PLpIkg8OmuX-LtRw7om1-EV6aJMRKjbSSR
// https://leetcode.com/problems/partition-labels/
// https://github.com/MAZHARMIK/Interview_DS_Algo/blob/master/Arrays/Two%20Pointer/Partition%20Labels.cpp
public class PartitionLabels {
    public static void main(String[] args) {

        System.out.println(partitionLabels("ababcbacadefegdehijhklij"));
    }
    public static List<Integer> partitionLabels(String s) {
        int n = s.length();
        List<Integer> result = new ArrayList<>();

        // Last Occurence
        int []lastIndex = new int[26];
        for (int i=0;i<n;i++)
            lastIndex[s.charAt(i)-'a'] = i;

        int i = 0;
        int start = 0, end = 0;
        while (i < n) {
            end = Math.max(end, lastIndex[s.charAt(i)-'a']);
            if (i == end) {
                result.add(end - start + 1);
                start = end + 1;
            }
            i++;
        }
        return result;
    }
}
