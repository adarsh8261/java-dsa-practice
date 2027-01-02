package Arrays;

/*
 * Problem: Maximum Subarray
 * LeetCode: https://leetcode.com/problems/maximum-subarray/
 *
 * Approach:
 * Use Kadane's Algorithm.
 * Maintain currentSum to track the maximum subarray sum ending
 * at the current index and maxSum to track the global maximum.
 *
 * At each index, decide whether to start a new subarray or
 * extend the previous subarray.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class MaximumSubarray {

    public int maxSubArray(int[] nums) {

        int currentSum = nums[0];
        int maxSum = nums[0];

        for (int i = 1; i < nums.length; i++) {

            currentSum = Math.max(nums[i], currentSum + nums[i]);

            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }
}