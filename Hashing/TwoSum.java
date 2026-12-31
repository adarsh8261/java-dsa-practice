

/*
 * Problem: Two Sum
 * LeetCode: https://leetcode.com/problems/two-sum/
 *
 * Approach:
 * Use a HashMap to store previously visited numbers
 * and their indices. For each number, calculate its
 * complement and check whether it already exists.
 *
 * Time Complexity: O(n) average
 * Space Complexity: O(n)
 */

package Hashing;
import java.util.HashMap;

class TwoSum {

    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }

            map.put(nums[i], i);
        }

        return new int[]{-1, -1};
    }
}
