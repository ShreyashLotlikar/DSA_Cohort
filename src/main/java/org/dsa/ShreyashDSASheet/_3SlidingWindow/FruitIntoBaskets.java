package org.dsa.ShreyashDSASheet._3SlidingWindow;

import java.util.HashMap;

// https://leetcode.com/problems/fruit-into-baskets/
// https://youtu.be/QBi5_btsse4
public class FruitIntoBaskets {
    public static void main(String[] args) {
        int []fruits = {1,2,1};
        System.out.println(totalFruit(fruits));
    }
    public static int totalFruit(int[] fruits) {
        int left = 0, ans = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int right = 0;right < fruits.length;right++) {
            map.put(fruits[right], map.getOrDefault(fruits[right],0)+1);

            while (map.size() > 2) {
                map.put(fruits[left], map.get(fruits[left]-1));
                if (map.get(fruits[left]) == 0)
                    map.remove(fruits[left]);
                left++;
            }
            ans = Math.max(ans, right - left + 1);
        }
        return ans;
    }
}
