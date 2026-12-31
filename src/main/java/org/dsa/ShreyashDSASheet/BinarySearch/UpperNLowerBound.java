package org.dsa.ShreyashDSASheet.BinarySearch;

public class UpperNLowerBound {
    public static void main(String[] args) {

        int[] arr = {1, 2, 4, 4, 5, 7, 9, 11};
        int target = 4;

//        System.out.println(lowerBound(arr, target));
//        System.out.println(lowerBound(arr, 10));

        //System.out.println(upperBound(arr,8));
    }
    public static int upperBound(int []nums,int target) {
        int left = 0, right = nums.length-1;
        int ans = nums.length;
        while (left <= right) {
            int mid = left + (right-left)/2;
            if (nums[mid] > target) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return ans;
    }
    public static int lowerBound(int []nums,int target) {
        int left = 0, right = nums.length-1;
        int ans = nums.length;
        while (left <= right) {
            int mid = left + (right-left)/2;
            if (nums[mid] >= target) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return ans;
    }
}
