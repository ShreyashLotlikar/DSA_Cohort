package org.dsa.ShreyashDSASheet._3SlidingWindow;

public class SlidingWindowTemplate {
    public static void main(String[] args) {
        //1. Constant Window
        //Example : maxConsecutiveSum
        constantWindow();
    }
    public static void constantWindow(){
        //maxConsecutiveSum
        int[] arr = {-1, 2, 3, 3, 4, 5, -1};
        int K = 4;
        int n = arr.length;

        //Edge case: if array size < k, return 0;
        if (n < K) return;
        int l = 0;
        int r = K - 1;
        int sum = 0, maxSum = 0;

        //1. Compute sum of first k elements
        for (int i=0;i<=r;i++)
            sum += arr[i];

        maxSum = sum;

        //2. Slide the window
        while (r < n - 1) {
            sum = sum - arr[l] + arr[r+1]; // update sum
            maxSum = Math.max(maxSum, sum); // update maxSum
            l++;
            r++;
        }
        System.out.println("maxSum " +maxSum);
    }

}
