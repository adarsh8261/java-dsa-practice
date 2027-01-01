package TwoPointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
 * Problem: 3Sum
 * LeetCode: https://leetcode.com/problems/3sum/
 *
 * Approach:
 * 1. Sort the array.
 * 2. Fix one element using the outer loop.
 * 3. Use two pointers (left and right) to find
 *    two other elements whose sum with the fixed
 *    element equals zero.
 * 4. Move pointers according to whether the sum
 *    is positive or negative.
 * 5. Skip duplicate values to avoid duplicate triplets.
 *
 * Time Complexity: O(n^2)
 * Auxiliary Space Complexity: O(1), excluding sorting overhead.
 * Output Space Complexity: O(k), where k is the number of triplets.
 */

public class ThreeSum {

    public List<List<Integer>> threeSum(int[] nums) {

        Arrays.sort(nums);

        List<List<Integer>> result = new ArrayList<>();
        int n = nums.length;

        for (int i = 0; i < n - 2; i++) {

            // Skip duplicate starting values
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int left = i + 1;
            int right = n - 1;

            while (left < right) {

                int sum = nums[i] + nums[left] + nums[right];

                if (sum > 0) {
                    right--;
                }
                else if (sum < 0) {
                    left++;
                }
                else {
                    result.add(Arrays.asList(
                        nums[i], nums[left], nums[right]
                    ));

                    left++;
                    right--;

                    // Skip duplicate left values
                    while (left < right &&
                           nums[left] == nums[left - 1]) {
                        left++;
                    }

                    // Skip duplicate right values
                    while (left < right &&
                           nums[right] == nums[right + 1]) {
                        right--;
                    }
                }
            }
        }

        return result;
    }
}