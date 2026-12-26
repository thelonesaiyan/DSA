/**
 * Problem 2: Move Zeroes
 * <p>
 * Move all the 0s in the array to the end, keeping the other elements
 * in their original order. Change the array in place.
 * <p>
 * [0, 1, 0, 3, 12]  ->  [1, 3, 12, 0, 0]
 * <p>
 * Goal: O(n) time, O(1) extra space. No second array, no sorting.
 */
public class MoveZeroes {

    static void moveZeroes(int[] nums) {
        /*
        Approach: We will keep two pointers one will stay at 0 and another will move forward and whenever it found the non-zero element
        we will swap the values and move the 0 pointer forward
         */

        if (nums.length == 0 || nums.length == 1) {
            return;
        }

        int read = 0;
        int write = 0;

        while (read < nums.length) {
            if (nums[read] != 0) {
                int temp = nums[write];
                nums[write] = nums[read];
                nums[read] = temp;
                write++;
            }
            read++;
        }
    }

    public static void main(String[] args) {
        check(new int[]{0, 1, 0, 3, 12}, new int[]{1, 3, 12, 0, 0});
        check(new int[]{1, 2, 3}, new int[]{1, 2, 3});
        check(new int[]{0, 0, 0}, new int[]{0, 0, 0});
        check(new int[]{0, 0, 1}, new int[]{1, 0, 0});
        check(new int[]{4, 0, 5, 0, 0, 6}, new int[]{4, 5, 6, 0, 0, 0});
        check(new int[]{-1, 0, -2}, new int[]{-1, -2, 0});
        check(new int[]{0}, new int[]{0});
        check(new int[]{}, new int[]{});
    }

    private static void check(int[] nums, int[] expected) {
        String input = java.util.Arrays.toString(nums);
        moveZeroes(nums);
        System.out.println((java.util.Arrays.equals(nums, expected) ? "PASS " : "FAIL ")
                + input
                + " expected " + java.util.Arrays.toString(expected)
                + ", got " + java.util.Arrays.toString(nums));
    }
}
