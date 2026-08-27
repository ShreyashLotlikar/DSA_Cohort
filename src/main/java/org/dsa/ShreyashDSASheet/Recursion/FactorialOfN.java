package org.dsa.ShreyashDSASheet.Recursion;
// https://www.geeksforgeeks.org/problems/factorial5739/1
//Linear
public class FactorialOfN {
    public static void main(String[] args) {

        System.out.println(factorial(5));
    }
    static int factorial(int n) {
        // code here
        if (n <= 1)
            return 1;
        return n * factorial(n-1);
    }
}
