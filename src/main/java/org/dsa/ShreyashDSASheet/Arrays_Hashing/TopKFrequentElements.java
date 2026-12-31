package org.dsa.ShreyashDSASheet.Arrays_Hashing;

import java.util.HashMap;
import java.util.PriorityQueue;

// https://leetcode.com/problems/top-k-frequent-elements/description/
public class TopKFrequentElements {
    public static void main(String[] args) {

        int []nums = {1,1,1,2,2,3};
        int k = 2;
        int []result = new int[k];
        result = topKFrequent(nums, k);
        for (int i : result)
            System.out.print(" "+i);

    }
    public static int[] topKFrequent(int[] nums, int k) {
        // Step 1 : Count Frequency
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int num : nums)
            map.put(num, map.getOrDefault(num, 0)+1);

        //Step 2:
        PriorityQueue<Integer> pq = new PriorityQueue<>(
                (a,b) -> map.get(b) - map.get(a)
        );

        pq.addAll(map.keySet());

        int[] result = new int[k];
        for (int i=0;i<k;i++)
            result[i] = pq.poll();
        return result;
    }
}
