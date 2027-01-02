package BinarySearch;

/*
 * Problem: Search Insert Position
 * LeetCode: https://leetcode.com/problems/search-insert-position/
 *
 * Approach:
 * Use binary search to find the target.
 * If found, return its index.
 * Otherwise, return left, which represents the correct insertion position.
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */

public class SearchInsertPosition {

    public int searchInsert(int[] nums, int target) {

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            }
            else if (nums[mid] < target) {
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }

        return left;
    }
}
