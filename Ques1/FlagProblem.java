package Ques1;
// Task: You are given an array containing only 0s, 1s, and 2s (e.g., [2, 0, 2, 1, 1, 0]). 
// Sort the array in-place so that objects of the same color are adjacent, in the order 0, 1, and 2. 
// Constraint: Do this in a single pass $O(n)$ time complexity and $O(1)$ constant space.  
public class FlagProblem {
    public static void main(String[] args) {
        int[] arr = {2, 0, 2, 1, 1, 0,0,0,0,0,0,0,0,0,0,0,0,0,0,0};
        sortColors(arr);
        for (int num : arr) {
            System.out.print(num + " ");
        }
    
    }

    public static void sortColors(int[] nums) {
        int low = 0, mid = 0, high = nums.length - 1;

        while (mid <= high) {
            if (nums[mid] == 0) {
                swap(nums, low, mid);
                low++;
                mid++;
            } else if (nums[mid] == 1) {
                mid++;
            } else { // nums[mid] == 2
                swap(nums, mid, high);
                high--;
            }
        }
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}