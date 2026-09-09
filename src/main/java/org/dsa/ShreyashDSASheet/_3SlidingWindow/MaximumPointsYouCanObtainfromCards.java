package org.dsa.ShreyashDSASheet._3SlidingWindow;
// https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/description/
public class MaximumPointsYouCanObtainfromCards {
    public static void main(String[] args) {
        int []cardPoints = {1,2,3,4,5,6,1};
        int k = 3;
        System.out.println(maxScore(cardPoints, k));
    }
    public static int maxScore(int[] cardPoints, int k) {
        int Lsum = 0, Rsum = 0, maxSum = 0;
        for (int i=0;i<k;i++)
            Lsum = Lsum + cardPoints[i];

        maxSum = Lsum;
        int Rindex = cardPoints.length - 1;
        for (int i = k-1;i>=0;i--) {
            Lsum = Lsum - cardPoints[i];
            Rsum = Rsum + cardPoints[Rindex];
            Rindex--;
            maxSum = Math.max(maxSum, Lsum + Rsum);
        }
        return maxSum;
    }
}
