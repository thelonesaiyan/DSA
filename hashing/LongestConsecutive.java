import java.util.HashSet;
import java.util.Set;


/**
 * Problem 9: Longest Consecutive Sequence
 * <p>
 * Return the length of the longest run of consecutive integers that can be
 * formed from the values in the array. They may appear in any order, and
 * duplicates count once.
 * <p>
 * [100, 4, 200, 1, 3, 2]  ->  4  (the run 1, 2, 3, 4)
 * <p>
 * Goal: O(n) time. No sorting.
 */
public class LongestConsecutive {

    static int longestConsecutive(int[] nums) {
        // write your solution here

        // Approach : put all numbers into a set
        // best = 0
        //for each x in the set:
        //    if x is the start of a run:  x-1 not exits      <- your check
        //        count upwards while the next number is in the set
        //        update best
        // return best

        if (nums.length < 2) {
            return nums.length;
        }

        int longestSequenceLength = 0;
        Set<Integer> intSet = new HashSet<>();
        for (int n : nums) {
            intSet.add(n);
        }

        for (int n : intSet) {
            if (!intSet.contains(n - 1)) {
                int currentSeqLength = 1;
                int nextNumber = n;
                while (intSet.contains(nextNumber + 1)) {
                    currentSeqLength++;
                    nextNumber = nextNumber + 1;
                }

                longestSequenceLength = longestSequenceLength > currentSeqLength ?
                        longestSequenceLength : currentSeqLength;
            }
        }

        return longestSequenceLength;
    }

    public static void main(String[] args) {
        check(new int[]{100, 4, 200, 1, 3, 2}, 4);
        check(new int[]{0, 3, 7, 2, 5, 8, 4, 6, 0, 1}, 9);
        check(new int[]{1, 2, 2, 3}, 3);
        check(new int[]{-2, -1, 0, 5, 6}, 3);
        check(new int[]{10, 5, 20}, 1);
        check(new int[]{5, 4, 3, 2, 1}, 5);
        check(new int[]{7}, 1);
        check(new int[]{}, 0);
    }

    private static void check(int[] nums, int expected) {
        int actual = longestConsecutive(nums);
        System.out.println((actual == expected ? "PASS " : "FAIL ")
                + java.util.Arrays.toString(nums)
                + " expected " + expected + ", got " + actual);
    }
}
