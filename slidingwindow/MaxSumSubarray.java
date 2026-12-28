/**
 * Problem 10: Maximum Sum Subarray of Size K
 * <p>
 * Return the largest sum of any k elements that sit next to each other.
 * k is at least 1. If the array has fewer than k elements, return 0.
 * <p>
 * [2, 1, 5, 1, 3, 2], k = 3  ->  9  (5 + 1 + 3)
 * <p>
 * Goal: O(n) time, O(1) extra space.
 */
public class MaxSumSubarray {

    static int maxSum(int[] nums, int k) {
        /*
        Approach: find the first k element sum, then traverse the remaining kth to n-1 index elements in array,
        update the max sum values using the foerula of
        newSum = oldSum + arr[i] - arr[i-k]
        maxSum = Max(newSum, maxSum)
         */

        if (nums.length < k) {
            return 0;
        }

        int maxSum = 0;
        for (int i = 0; i < k; i++) {
            maxSum += nums[i];
        }

        int oldSum = maxSum;
        for (int i = k; i < nums.length; i++) {
            int currWindowSum = oldSum + nums[i] - nums[i - k];
            oldSum = currWindowSum;
            maxSum = maxSum > currWindowSum ? maxSum : currWindowSum;
        }

        return maxSum;
    }

    public static void main(String[] args) {
        check(new int[]{2, 1, 5, 1, 3, 2}, 3, 9);
        check(new int[]{2, 3, 4, 1, 5}, 2, 7);
        check(new int[]{1, 2, 3}, 3, 6);
        check(new int[]{4, 9, 2}, 1, 9);
        check(new int[]{9, 8, 1, 1}, 2, 17);
        check(new int[]{1, 1, 8, 9}, 2, 17);
        check(new int[]{-5, -2, -8, -1}, 2, -7);
        check(new int[]{1, 2}, 3, 0);
        check(new int[]{}, 1, 0);
    }

    private static void check(int[] nums, int k, int expected) {
        int actual = maxSum(nums, k);
        System.out.println((actual == expected ? "PASS " : "FAIL ")
                + java.util.Arrays.toString(nums) + " k=" + k
                + " expected " + expected + ", got " + actual);
    }
}
