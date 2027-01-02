package Arrays;

/*
 * Problem: Trapping Rain Water
 * LeetCode: https://leetcode.com/problems/trapping-rain-water/
 *
 * Approach:
 * 1. Create leftMax and rightMax arrays.
 * 2. Store the maximum height from the left and right for each index.
 * 3. Calculate trapped water at each index using the minimum of both maximums.
 * 4. Add the trapped water to totalWater.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

public class TrappingRainWater {

    public int trap(int[] height) {

        int n = height.length;

        if (n < 3) {
            return 0;
        }

        int[] leftMax = new int[n];
        int[] rightMax = new int[n];

        int water = 0;
        int totalWater = 0;

        leftMax[0] = height[0];
        rightMax[n - 1] = height[n - 1];

        for (int i = 1; i < n; i++) {
            leftMax[i] = Math.max(leftMax[i - 1], height[i]);
        }

        for (int i = n - 2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], height[i]);
        }

        for (int i = 0; i < n; i++) {
            water = Math.min(leftMax[i], rightMax[i]) - height[i];
            totalWater += water;
        }

        return totalWater;
    }
}