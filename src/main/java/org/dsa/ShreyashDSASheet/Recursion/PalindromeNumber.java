package org.dsa.ShreyashDSASheet.Recursion;
// https://www.geeksforgeeks.org/problems/palindrome0746/1
//Linear
// do in pen n paper
public class PalindromeNumber {
    public static void main(String[] args) {

        System.out.println(isPalindrome(232));
    }
    public static boolean isPalindrome(int n) {
        // code here
        int reversed = reverseNumber(n, 0);
        return reversed == n;
    }

    private static int reverseNumber(int n, int reverse) {
        if (n == 0) return reverse;
        reverse = reverse * 10 + n % 10;
        return reverseNumber(n/10, reverse);
    }

}
