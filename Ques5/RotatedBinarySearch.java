package Ques5;
/*
Task:
There is an integer array sorted in ascending order, but rotated at unknown pivot.
Example: [4,5,6,7,0,1,2]
Given target, return its index else -1.

Constraint: O(log n)

Example:
Input: arr = [4,5,6,7,0,1,2], target = 0
Output: 4
*/

public class RotatedBinarySearch {

    public static int search(int[] nums, int target) {

        int left = 0, right = nums.length - 1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (nums[mid] == target)
                return mid;

            // left sorted
            if (nums[left] <= nums[mid]) {

                if (target >= nums[left] && target < nums[mid])
                    right = mid - 1;
                else
                    left = mid + 1;
            }
            else { // right sorted

                if (target > nums[mid] && target <= nums[right])
                    left = mid + 1;
                else
                    right = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {

        int[] arr = {4,5,6,7,0,1,2};
        int target = 0;

        System.out.println("Index = " + search(arr, target));
    }
}
