// Problem 12: Find Subarray with Maximum Sum
// Description: Find the contiguous subarray with the maximum sum.
// Algorithm (Kadane's Algorithm):
// 1. Initialize maxSum and currentSum to first element.
// 2. Traverse the array from second element.
// 3. currentSum = max(current element, currentSum + current element)
// 4. maxSum = max(maxSum, currentSum)
// 5. maxSum contains maximum subarray sum.

public class MaxSubArraySum {

    public static int maxSubArraySum(int[] arr) {
        int maxSum = arr[0];
        int currentSum = arr[0];

        for (int i = 1; i < arr.length; i++) {
            currentSum = Math.max(arr[i], currentSum + arr[i]);
            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }

    public static void main(String[] args) {
        int[] arr = {3, -2, 5, -1, 6, -3, 2};
        int result = maxSubArraySum(arr);
        System.out.println("Maximum subarray sum is: " + result);
    }
}