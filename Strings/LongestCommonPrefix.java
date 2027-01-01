
package Strings;

/*
 * Problem: Longest Common Prefix
 * LeetCode: https://leetcode.com/problems/longest-common-prefix/
 *
 * Approach:
 * Use the first string as a reference.
 * Compare its characters with the characters at the
 * same position in every other string.
 * Stop when a mismatch occurs or a string ends.
 * Return the matching prefix.
 *
 * Time Complexity: O(n * m)
 * Space Complexity: O(1)
 *
 * n = number of strings
 * m = length of the shortest string
 */

public class LongestCommonPrefix {

    public String longestCommonPrefix(String[] strs) {

        if (strs == null || strs.length == 0) {
            return "";
        }

        for (int i = 0; i < strs[0].length(); i++) {

            char currentChar = strs[0].charAt(i);

            for (int j = 1; j < strs.length; j++) {

                if (i >= strs[j].length() ||
                    strs[j].charAt(i) != currentChar) {

                    return strs[0].substring(0, i);
                }
            }
        }

        return strs[0];
    }
}

