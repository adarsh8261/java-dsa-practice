
package Math;

/*
 * Problem: Reverse Integer
 * LeetCode: https://leetcode.com/problems/reverse-integer/
 *
 * Approach:
 * Extract the last digit using modulo (%) and build
 * the reversed number by multiplying the result by 10.
 * Remove the last digit using integer division (/).
 * Check for integer overflow before updating the result.
 *
 * Time Complexity: O(log10(n))
 * Space Complexity: O(1)
 */

public class ReverseInteger {

    public int reverse(int x) {
        int reversed = 0;

        while (x != 0) {
            int digit = x % 10;
            x /= 10;

            if (reversed > Integer.MAX_VALUE / 10 ||
                (reversed == Integer.MAX_VALUE / 10 && digit > 7)) {
                return 0;
            }

            if (reversed < Integer.MIN_VALUE / 10 ||
                (reversed == Integer.MIN_VALUE / 10 && digit < -8)) {
                return 0;
            }

            reversed = reversed * 10 + digit;
        }

        return reversed;
    }
}
