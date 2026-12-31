
package Hashing;

/*
 * Problem: Contains Duplicate
 * LeetCode: https://leetcode.com/problems/contains-duplicate/
 *
 * Approach:
 * Use a HashSet to store elements encountered so far.
 * Before inserting each element, check whether it already
 * exists in the set. If it does, a duplicate is found.
 * Otherwise, add the element to the set.
 *
 * Time Complexity: O(n) average
 * Space Complexity: O(n)
 */

import java.util.HashSet;

public class ContainsDuplicate {

    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {
            if (set.contains(nums[i])) {
                return true;
            }

            set.add(nums[i]);
        }

        return false;
    }
}
