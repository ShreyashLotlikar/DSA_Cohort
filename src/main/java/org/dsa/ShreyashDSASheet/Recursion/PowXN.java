package org.dsa.ShreyashDSASheet.Recursion;
// https://leetcode.com/problems/powx-n/description/
// linear || go through again
public class PowXN {
    public static void main(String[] args) {

       //System.out.println(myPow(2,10));
       // System.out.println(myPow(2.00000,  -2));
    }
    /* Stack Overflow
    public static double myPow(double x, int n) {

        if (n < 0)
            return 1 / myPow(x, -n);
        if (n == 0) return 1;
        return x * myPow(x, n-1);
    }*/
    public double myPow(double x, int n) {
        long N = n;
        if (N < 0) {
            x = 1 / x;
            N = -N;
        }
        return fastPow(x, N);
    }

    private double fastPow(double x, long n) {
        if (n == 0) return 1.0;
        double half = fastPow(x, n / 2);
        if (n % 2 == 0)
            return half * half;
        else
            return half * half * x;
    }
}
