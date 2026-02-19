/*
Task:
Given array and integer k, find maximum sum of contiguous subarray of size k.

Example:
arr = [2,1,5,1,3,2], k = 3
Output: 9   (subarray [5,1,3])
*/
package Ques7;
public class MaxSumK {

    public static int maxSum(int[] arr, int k) {
        
//     this will handle the edge case of null and less than k elements
        if (arr == null || arr.length < k) return -1;

        int windowSum = 0;

        // first window
        for (int i = 0; i < k; i++)
            windowSum += arr[i];

        int maxSum = windowSum;

        // slide window
        for (int i = k; i < arr.length; i++) {

            windowSum += arr[i];      // add next
            windowSum -= arr[i - k];  // remove first

            maxSum = Math.max(maxSum, windowSum);
        }

        return maxSum;
    }

    public static void main(String[] args) {

        int[] arr = {2,1,5,1,3,2};
        int k = 3;

        System.out.println("Max sum = " + maxSum(arr, k));
    }
}
