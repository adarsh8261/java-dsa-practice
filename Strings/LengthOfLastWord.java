package Strings;

/*
 * Problem: Length of Last Word
 * LeetCode: https://leetcode.com/problems/length-of-last-word/
 *
 * Approach:
 * Traverse the string from right to left.
 * First, skip all trailing spaces.
 * Then count characters until reaching another space
 * or the beginning of the string.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class LengthOfLastWord {

    public int lengthOfLastWord(String s) {

        int count = 0;
        int i = s.length() - 1;

        while (i >= 0 && s.charAt(i) == ' ') {
            i--;
        }

        while (i >= 0 && s.charAt(i) != ' ') {
            count++;
            i--;
        }

        return count;
    }
}