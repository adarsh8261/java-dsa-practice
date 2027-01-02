package BinarySearch;

/*
 * Problem: Find First and Last Position of Element in Sorted Array
 * LeetCode: https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/
 *
 * Approach:
 * Perform two separate binary searches.
 * The first search finds the first occurrence by continuing left.
 * The second search finds the last occurrence by continuing right.
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */

public class FindFirstAndLastPosition {

    public int[] searchRange(int[] nums, int target) {

        int first = findFirst(nums, target);
        int last = findLast(nums, target);

        return new int[]{first, last};
    }

    public int findFirst(int[] nums, int target) {

        int left = 0;
        int right = nums.length - 1;
        int result = -1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                result = mid;
                right = mid - 1;
            }
            else if (nums[mid] < target) {
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }

        return result;
    }

    public int findLast(int[] nums, int target) {

        int left = 0;
        int right = nums.length - 1;
        int result = -1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                result = mid;
                left = mid + 1;
            }
            else if (nums[mid] < target) {
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }

        return result;
    }
}