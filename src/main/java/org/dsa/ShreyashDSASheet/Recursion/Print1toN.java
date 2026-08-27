package org.dsa.ShreyashDSASheet.Recursion;
//https://www.geeksforgeeks.org/problems/print-1-to-n-without-using-loops3621/1
//Linear
public class Print1toN {
    public static void main(String[] args) {

        printTillN(10);
    }
    public static void printTillN(int n) {
        // code here
       if (n == 0) return; //base case
        printTillN(n-1);
        System.out.print(" "+n);
    }
}
