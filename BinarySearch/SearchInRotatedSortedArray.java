
package BinarySearch;

/*
 * Problem: Search in Rotated Sorted Array
 * LeetCode: https://leetcode.com/problems/search-in-rotated-sorted-array/
 *
 * Approach:
 * Use modified binary search.
 * Identify which half of the array is sorted.
 * Check whether the target lies within that sorted half.
 * Eliminate the half that cannot contain the target.
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */

public class SearchInRotatedSortedArray {

    public int search(int[] nums, int target) {

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            }

            if (nums[left] <= nums[mid]) {

                if (target >= nums[left] && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }

            } else if (nums[mid] <= nums[right]) {

                if (target > nums[mid] && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        return -1;
    }
}

