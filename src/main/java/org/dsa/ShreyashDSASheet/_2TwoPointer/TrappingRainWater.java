package org.dsa.ShreyashDSASheet._2TwoPointer;
// https://leetcode.com/problems/trapping-rain-water/description/
public class TrappingRainWater {
    public static void main(String[] args) {

        int []height = {0,1,0,2,1,0,1,3,2,1,2,1};
        System.out.println(trap(height));
    }
    public static int trap(int[] height) {
        //brute
        if (height == null || height.length == 0)
            return 0;
        int n = height.length;
        int trapWater = 0;
        for (int i=0;i<height.length;i++) {
            int leftMax = 0, rightMax = 0;

            //find the left tallest
            for (int j=0;j<=i;j++)
                leftMax = Math.max(leftMax, height[j]);

            //find the right tallest
            for (int j=i;j<n;j++)
                rightMax = Math.max(rightMax, height[j]);

            trapWater += Math.min(leftMax,rightMax) - height[i];
        }
        return trapWater;
    }
}
