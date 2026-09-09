package org.dsa.ShreyashDSASheet._3SlidingWindow;

import java.util.Deque;
import java.util.LinkedList;

// https://leetcode.com/problems/sliding-window-maximum/
// https://youtu.be/29OnjVQ-fk4
// need to do dry run
public class SlidingWindowMaximumArrayNum {
    public static void main(String[] args) {
        int []nums = {1,3,-1,-3,5,3,6,7};
        int k = 3;
        int []result = maxSlidingWindow(nums, k);
        for (int i : result)
            System.out.print(" "+i);
    }
    public static int[] maxSlidingWindow(int[] num, int k) {
        int n = num.length;
        int []result = new int[n-k+1];
        Deque<Integer> deque = new LinkedList<>();

        for (int right=0;right<n;right++) {

            while (!deque.isEmpty() && deque.peekFirst() <= right-k)
                deque.pollFirst();
            while (!deque.isEmpty() && num[deque.peekLast()] < num[right])
                deque.pollLast();

            deque.addLast(right);
            if (right >= k-1)
                result[right-k+1] = num[deque.peekFirst()];
        }
        return result;
    }
}
