
package TwoPointers;

/*
 * Problem: Container With Most Water
 * LeetCode: https://leetcode.com/problems/container-with-most-water/
 *
 * Approach:
 * Use the Two Pointers technique.
 * Initialize one pointer at the beginning and another
 * at the end of the array.
 * Calculate the area using the distance between the
 * pointers and the smaller boundary height.
 * Update the maximum area and move the pointer pointing
 * to the shorter boundary to potentially find a larger area.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class ContainerWithMostWater {

    public int maxArea(int[] height) {
        int maxArea = 0;
        int width;
        int left = 0;
        int right = height.length - 1;
        int currentArea = 0;

        while (left < right) {
            width = right - left;
            currentArea = width * Math.min(height[left], height[right]);
            maxArea = Math.max(currentArea, maxArea);

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxArea;
    }
}
