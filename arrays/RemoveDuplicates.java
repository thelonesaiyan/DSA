/**
 * Problem 3: Remove Duplicates from Sorted Array
 * <p>
 * The array is sorted in ascending order. Move each distinct value to the
 * front, keeping the order, and return how many distinct values there are (k).
 * Only the first k positions matter afterwards.
 * <p>
 * [1, 1, 2, 2, 3]  ->  returns 3, array starts with [1, 2, 3]
 * <p>
 * Goal: O(n) time, O(1) extra space. Change the array in place.
 */
public class RemoveDuplicates {

    static int removeDuplicates(int[] nums) {
        // write your solution here
        /*
        Approach: will keep the 1 pointer for distinct values indexes, it will move only if the swap happens, by 1 point,
        the other pointer is read which will traverse each value 1 by 1 if both are same value do not nothing and move forward.
         */
        if (nums.length < 2) {
            return nums.length;
        }

        int write = 0;
        for (int read = 1; read < nums.length; read++) {
            if (nums[read] != nums[write]) {
                write++;
                int temp = nums[write];
                nums[write] = nums[read];
                nums[read] = temp;
            }
        }

        return write + 1;
    }

    public static void main(String[] args) {
        check(new int[]{1, 1, 2, 2, 3}, new int[]{1, 2, 3});
        check(new int[]{1, 2, 3}, new int[]{1, 2, 3});
        check(new int[]{5, 5, 5, 5}, new int[]{5});
        check(new int[]{-3, -3, 0, 0, 4}, new int[]{-3, 0, 4});
        check(new int[]{7}, new int[]{7});
        check(new int[]{}, new int[]{});
    }

    private static void check(int[] nums, int[] expected) {
        String input = java.util.Arrays.toString(nums);
        int k = removeDuplicates(nums);
        boolean ok = k == expected.length
                && java.util.Arrays.equals(java.util.Arrays.copyOf(nums, k), expected);
        System.out.println((ok ? "PASS " : "FAIL ") + input
                + " expected " + java.util.Arrays.toString(expected)
                + ", got k=" + k + " array " + java.util.Arrays.toString(nums));
    }
}
