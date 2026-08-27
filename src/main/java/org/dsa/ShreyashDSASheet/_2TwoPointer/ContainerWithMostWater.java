package org.dsa.ShreyashDSASheet._2TwoPointer;
// https://leetcode.com/problems/container-with-most-water/description/
public class ContainerWithMostWater {
    public static void main(String[] args) {

        int []height = {1,8,6,2,5,4,8,3,7};
        System.out.println(maxArea(height));

        int []height1 = {1,8,6,2,5,4,8,3,7};
        System.out.println(maxAreaSimple(height1));
    }
    public static int maxAreaSimple(int[] height) {
        int left = 0, right = height.length-1;
        int maxArea = 0;
        while (left < right) {
            int h = Math.min(height[left], height[right]);
            int width = right - left;
            int area = h * width;
            maxArea = Math.max(area, maxArea);

            if (height[left] < height[right])
                left++;
            else
                right--;
        }
        return maxArea;
    }
        public static int maxArea(int[] height) {

        int i = 0, j = height.length - 1;
        int area = 0;
        while (i < j) {
            int tempArea = Math.min(height[i],height[j]) * (j-i);
            area = Math.max(area, tempArea);

            // whom to move
            if (height[i] <= height[j])
                i++;
            else
                j--;
        }
        return area;
    }
}
