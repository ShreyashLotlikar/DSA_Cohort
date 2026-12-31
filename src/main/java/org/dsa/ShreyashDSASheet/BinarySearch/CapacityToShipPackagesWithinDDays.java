package org.dsa.ShreyashDSASheet.BinarySearch;
// https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/description/
public class CapacityToShipPackagesWithinDDays {
    public static void main(String[] args) {

        int []weights = {1,2,3,4,5,6,7,8,9,10};
        int days = 5;
        System.out.println(shipWithinDays(weights,days));
    }
    public static int shipWithinDays(int[] weights, int days) {
        int low = 0;
        int high = 0;

        //Step1: Find search space
        for (int weight : weights) {
            low = Math.max(low, weight);
            high += weight;
        }

        //Step 2: Binary search
        while (low <= high) {
            int mid = low + (high - low) / 2;
            // Step 3: Check feasibility
            if (isPossible(weights, days, mid))
                high = mid - 1;
            else
                low = mid + 1;
        }
        return low;
    }
    // step 4: Helper Function
    private static boolean isPossible(int[] weights, int days, int capacity) {
        int requiredDays = 1;
        int currentWeight = 0;

        for (int weight : weights) {
            if (currentWeight + weight > capacity) {
                requiredDays++;
                currentWeight = 0;
            }
            currentWeight += weight;
        }
        return requiredDays <= days;
    }
}
