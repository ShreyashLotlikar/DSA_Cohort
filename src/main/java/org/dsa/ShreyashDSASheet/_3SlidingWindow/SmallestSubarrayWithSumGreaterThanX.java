package org.dsa.ShreyashDSASheet._3SlidingWindow;
// https://www.geeksforgeeks.org/problems/smallest-subarray-with-sum-greater-than-x5651/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=bottom_sticky_on_article
public class SmallestSubarrayWithSumGreaterThanX {
    public static void main(String[] args) {
        int x = 51;
        int arr[] = {1, 4, 45, 6, 0, 19};
        System.out.println(smallestSubWithSum(x, arr));
    }
    public static int smallestSubWithSum(int x, int[] arr) {
        int windowStart = 0;
        int sum = 0;
        int minLen = Integer.MAX_VALUE;
        int n = arr.length;

        for (int windowEnd = 0; windowEnd < n; windowEnd++) {
            sum += arr[windowEnd];

            while (windowStart <= windowEnd && sum > x) {
                minLen = Math.min(minLen, windowEnd - windowStart + 1); // record BEFORE removing
                sum -= arr[windowStart];
                windowStart++;
            }
        }

        return (minLen == Integer.MAX_VALUE) ? 0 : minLen;
    }
}
