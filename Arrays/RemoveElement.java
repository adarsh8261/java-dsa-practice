
package Arrays;

/*
 * Problem: Remove Element
 * LeetCode: https://leetcode.com/problems/remove-element/
 *
 * Approach:
 * Use two pointers.
 * Pointer j traverses the entire array.
 * Pointer i tracks the next position for a valid element.
 * If nums[j] is not equal to val, copy it to nums[i]
 * and increment i.
 * Return i as the number of remaining elements.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class RemoveElement {

    public int removeElement(int[] nums, int val) {

        int i = 0;

        for (int j = 0; j < nums.length; j++) {

            if (nums[j] != val) {
                nums[i] = nums[j];
                i++;
            }
        }

        return i;
    }
}


