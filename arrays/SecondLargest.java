/**
 * Problem 1: Second Largest Element
 * <p>
 * Given an array of non-negative integers, return the second largest
 * DISTINCT value. If there is none, return -1.
 * <p>
 * [12, 35, 1, 10, 34]  ->  34
 * [10, 10, 10]         ->  -1
 * <p>
 * Goal: O(n) time, O(1) extra space. No sorting.
 */
public class SecondLargest {

    static int secondLargest(int[] nums) {
        /*
        Approach: taking two numbers, max will point to the start of array and sec_max will be -1 as all the numbers are non -ve
        now we will loop over the array, whenever we find the number greater then max we will update the max, we will update the max to sec_max and
        new value as max
        if it is not greater than max then we will check if it is not equal to max and greater than secondmax
         */
        if (nums.length < 2) {
            return -1;
        }

        int max = nums[0];
        int secondMax = -1;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > max) {
                secondMax = max;
                max = nums[i];
            } else if (nums[i] > secondMax && nums[i] != max) {
                secondMax = nums[i];
            }
        }

        return secondMax;
    }

    public static void main(String[] args) {
        check(new int[]{12, 35, 1, 10, 34}, 34);
        check(new int[]{10, 5, 10}, 5);
        check(new int[]{10, 10, 10}, -1);
        check(new int[]{7}, -1);
        check(new int[]{}, -1);
        check(new int[]{1, 2, 3, 4, 5}, 4);
        check(new int[]{5, 4, 3, 2, 1}, 4);
        check(new int[]{0, 1}, 0);
    }

    private static void check(int[] nums, int expected) {
        int actual = secondLargest(nums);
        System.out.println((actual == expected ? "PASS " : "FAIL ")
                + java.util.Arrays.toString(nums)
                + " expected " + expected + ", got " + actual);
    }
}
