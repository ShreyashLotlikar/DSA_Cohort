package org.dsa.ShreyashDSASheet._2TwoPointer;

// https://leetcode.com/problems/sort-colors/description/
public class SortColors {
    public static void main(String[] args) {
        int []nums = {2,0,2,1,1,0};
        sortColors(nums);
        for (int i : nums)
            System.out.print(" " + i);
    }
    public static void sortColors(int[] arr) {
        int start = 0, mid = 0, end = arr.length-1;
        while (mid <= end) {
            if (arr[mid] == 0) {
                // swap(start, mid)
                swapNumber(arr, start, mid);
                start++;
                mid++;
            } else if (arr[mid] == 1) {
                mid++;
            } else {
                // swap(mid, end)
                swapNumber(arr, mid, end);
                end--;
            }
        }
    }

    private static void swapNumber(int[] arr, int pos1, int pos2) {
        int temp = arr[pos1];
        arr[pos1] = arr[pos2];
        arr[pos2] = temp;
    }
}
