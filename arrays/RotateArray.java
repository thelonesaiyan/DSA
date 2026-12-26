/**
 * Problem 5: Rotate Array
 * <p>
 * Rotate the array to the right by k steps, in place. k is 0 or more and
 * may be larger than the array length.
 * <p>
 * [1, 2, 3, 4, 5], k = 2  ->  [4, 5, 1, 2, 3]
 * <p>
 * Goal: O(n) time, O(1) extra space.
 */
public class RotateArray {

    static void reverse(int[] nums, int s, int e) {
        while (s < e) {
            int temp = nums[s];
            nums[s] = nums[e];
            nums[e] = temp;
            s++;
            e--;
        }
    }

    static void rotate(int[] nums, int k) {
       //  "reverse the last k, reverse the rest, then reverse the whole array".

        if (nums.length == 0) {
            return;
        }

        k = k % nums.length;

        if (k == 0) {
            return;
        }

        reverse(nums, nums.length - 1 - k + 1, nums.length - 1);
        reverse(nums, 0, nums.length - 1 - k);
        reverse(nums, 0, nums.length - 1);
    }

    public static void main(String[] args) {
        check(new int[]{1, 2, 3, 4, 5}, 2, new int[]{4, 5, 1, 2, 3});
        check(new int[]{1, 2, 3, 4, 5}, 1, new int[]{5, 1, 2, 3, 4});
        check(new int[]{1, 2, 3, 4, 5, 6}, 2, new int[]{5, 6, 1, 2, 3, 4});
        check(new int[]{1, 2, 3, 4, 5, 6, 7}, 3, new int[]{5, 6, 7, 1, 2, 3, 4});
        check(new int[]{1, 2, 3}, 0, new int[]{1, 2, 3});
        check(new int[]{1, 2, 3}, 3, new int[]{1, 2, 3});
        check(new int[]{1, 2, 3}, 4, new int[]{3, 1, 2});
        check(new int[]{9}, 5, new int[]{9});
        check(new int[]{}, 1, new int[]{});
    }

    private static void check(int[] nums, int k, int[] expected) {
        String input = java.util.Arrays.toString(nums);
        rotate(nums, k);
        System.out.println((java.util.Arrays.equals(nums, expected) ? "PASS " : "FAIL ")
                + input + " k=" + k
                + " expected " + java.util.Arrays.toString(expected)
                + ", got " + java.util.Arrays.toString(nums));
    }
}
