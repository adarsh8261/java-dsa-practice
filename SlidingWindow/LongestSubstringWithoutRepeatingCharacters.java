
package SlidingWindow;

/*
 * Problem: Longest Substring Without Repeating Characters
 * LeetCode: https://leetcode.com/problems/longest-substring-without-repeating-characters/
 *
 * Approach:
 * Use the Sliding Window technique with a HashSet.
 * Expand the window using the right pointer.
 * If a duplicate character is found, shrink the
 * window from the left until the duplicate is removed.
 * Update the maximum window length after each expansion.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(min(n, k))
 * where k is the character-set size.
 */

import java.util.HashSet;

public class LongestSubstringWithoutRepeatingCharacters {

    public int lengthOfLongestSubstring(String s) {
        int maxLength = 0;
        int left = 0;
        HashSet<Character> set = new HashSet<>();

        for (int right = 0; right < s.length(); right++) {

            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }

            set.add(s.charAt(right));
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}
