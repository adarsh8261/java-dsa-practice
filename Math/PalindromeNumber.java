
package Math;

/*
 * Problem: Palindrome Number
 * LeetCode: https://leetcode.com/problems/palindrome-number/
 *
 * Approach:
 * Reverse the entire number using modulo (%) to extract
 * digits and division (/) to remove digits.
 * Store the reversed number in a separate variable.
 * Finally, compare the reversed number with the original.
 *
 * Time Complexity: O(log10(n))
 * Space Complexity: O(1)
 */

public class PalindromeNumber {

    public boolean isPalindrome(int x) {
        int n = x;
        int rev = 0;

        while (n > 0) {
            int digit = n % 10;
            n /= 10;
            rev = rev * 10 + digit;
        }

        return rev == x;
    }
}

