package org.dsa.ShreyashDSASheet._2TwoPointer;

// https://leetcode.com/problems/reverse-vowels-of-a-string/description/
//https://youtu.be/pqzvpK8zTHU?list=PLpIkg8OmuX-LtRw7om1-EV6aJMRKjbSSR
public class ReverseVowelsofaString {
    public static void main(String[] args) {

        System.out.println(reverseVowels("IceCreAm"));
    }
    public static String reverseVowels(String s) {
        char []chars = s.toCharArray();
        int left = 0, right = chars.length-1;
        String vowels = "aeiouAEIOU";

        while (left < right) {
            if (vowels.indexOf(chars[left]) == -1)
                left++;
            else if (vowels.indexOf(chars[right]) == -1)
                right--;
            else {
                char temp = chars[left];
                chars[left] = chars[right];
                chars[right] = temp;
                left++;
                right--;
            }
        }
        return new String(chars);
    }
}
