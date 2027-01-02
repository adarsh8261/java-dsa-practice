package Arrays;

/*
 * Problem: Remove Duplicates from Sorted Array
 * LeetCode: https://leetcode.com/problems/remove-duplicates-from-sorted-array/
 *
 * Approach:
 * Use two pointers.
 * Pointer i tracks the position of the last unique element.
 * Pointer j scans the array.
 * When a new unique element is found, place it at nums[i + 1]
 * and increment i.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class RemoveDuplicatesFromSortedArray {

    public int removeDuplicates(int[] nums) {

        if (nums.length == 0) {
            return 0;
        }

        int i = 0;

        for (int j = 1; j < nums.length; j++) {

            if (nums[j] != nums[i]) {
                nums[i + 1] = nums[j];
                i++;
            }
        }

        return i + 1;
    }
}
