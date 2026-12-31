package org.dsa.Practise;

public class BinarySearchPrblms {
    public static void main(String[] args) {

        //System.out.println(mySqrt(6));
//        int []nums = {-1,0,3,5,9,12};
//        int target = 2;
//        System.out.println(binarySearchImpl(nums, target));

//        int []nums = {1,3,5,6};
//        int target = 5;
//        System.out.println(searchInsert1(nums,target));

//        int []nums = {4,5,6,7,0,1,2};
//        int target = 0;
//        System.out.println(search(nums,target));

//        int []nums = {3,4,5,1,2};
//        System.out.println(findMin(nums));

//        int []nums = {1,2,1,3,5,6,4};
//        System.out.println(findPeakElement(nums));

//        int []nums = {5,7,7,8,8,10};
//        int target = 8;
//        int []result = searchRange(nums, target);
//        System.out.println(result[0]+"=="+result[1]);

        int []piles = {3,6,7,11};
        int h = 8;
        System.out.println(minEatingSpeed(piles, h));
    }
    public static int[] searchRange(int[] nums, int target) {
        int first = findOccurence(nums, target, true);
        if(first == -1)
            return new int[]{-1,-1};
        int second = findOccurence(nums, target, false);
        return new int[] {first, second};
    }
    public static int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = 0;
        for (int pile: piles)
            high = Math.max(high, pile);

        int ans = high;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if(canEat(piles, h, mid)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }
    private static boolean canEat(int[] piles, int h, int k) {
        long hours = 0;
        for(int pile : piles) {
            hours += (pile + k - 1) / k;
        }
        return hours <= h;
    }

    private static int findOccurence(int[] nums, int target, boolean isFirst) {
        int left = 0, right = nums.length-1, result = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                result = mid;
                if (isFirst)
                    right = mid - 1;
                else
                    left = mid + 1;

            } else if (nums[mid] > target)
                right = mid - 1;
            else
                left = mid + 1;
        }
        return result;
    }
    public static int findPeakElement(int[] nums) {
        int left = 0, right = nums.length-1;
        while (left < right) {
            int mid = left + (right-left)/2;
            if (nums[mid] < nums[mid+1])
                left = mid + 1;
            else
                right = mid;
        }
        return left;
    }
    public static int findMin(int[] nums) {
       int left = 0, right = nums.length-1;
       while (left < right) {
           int mid = left + (right-left)/2;
           if (nums[mid] <= nums[right])
               right = mid;
           else
               left = mid + 1;
       }
       return nums[left];
    }
    public static int search(int[] nums, int target) {
        int left = 0, right = nums.length-1;
        while (left <= right) {
            int mid = left + (right-left) / 2;
            if (nums[mid] == target) return mid;
            if (nums[left] < nums[mid]) {
                // left side sorted
                if(nums[left] <= target && target <= nums[mid])
                    right = mid - 1;
                else
                    left = mid + 1;
            } else {
                // right side sorted
                if (nums[mid] <= target && target <= nums[right])
                    left = mid + 1;
                else
                    right = mid - 1;
            }
        }
        return -1;
    }
    public static int searchInsert1(int[] nums, int target) {
        int left = 0, right = nums.length-1;
        while (left <= right) {
            int mid = left + (right-left) / 2;
            if (nums[mid] == target)
                return mid;
            else if (nums[mid] > target)
                right = mid - 1;
            else
                left = mid + 1;
        }
        return left;
    }
    public static int binarySearchImpl(int[] nums, int target) {
        int left = 0, right = nums.length-1;
        while (left <= right) {
            int mid = left + (right-left) / 2;
            if(nums[mid] == target)
                return mid;
            else if (nums[mid] > target)
                right = mid - 1;
            else
                left = mid + 1;

        }
        return -1;
    }
    public static int mySqrt(int x) {
        if (x < 2) return x;
        long left = 1, right = x/2;
        while (left <= right) {
            long mid = left + (right-left) / 2;
            long square = mid * mid;

            if (square == x) return (int) mid;

            if (square > x) right = mid - 1;
            else left = mid + 1;
        }
        return (int) right;
    }
    public static int searchInsert(int[] nums, int target) {
        int left = 0, right = nums.length-1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target)
                return mid;
            else if (nums[mid] > target)
                right = mid - 1;
            else
                left = mid + 1;
        }
        return left;
    }
}
