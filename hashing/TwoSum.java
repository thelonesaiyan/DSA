import java.util.HashMap;
import java.util.Map;

/**
 * Problem 6: Two Sum
 * <p>
 * Return the indexes of the two elements that add up to target, smaller
 * index first. There is at most one such pair. You cannot use the same
 * element twice. If there is no pair, return an empty array.
 * <p>
 * [2, 7, 11, 15], target = 9  ->  [0, 1]
 * <p>
 * Goal: O(n) time. Extra space is allowed.
 */
public class TwoSum {

    static int[] twoSum(int[] nums, int target) {
        /*
        Approach : we create a new map which will store the indexes and values in the array, and with each iteration we
        will check the difference between target and nums[i] does our map contains that or not, once we get the result we will return
        the indexes by storing them in the array.
         */

        // default size as at most one pair exists
        int[] result = new int[]{-1, -1} ;

        if (nums.length < 2) {
            // because we need atleast 2  size array for a pair.
            return new int[0];
        }

        Map<Integer, Integer> valueMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int lookUp = target - nums[i];
            if (valueMap.get(lookUp) != null) {
                result[0] = valueMap.get(lookUp) < i ? valueMap.get(lookUp) : i;
                result[1] = valueMap.get(lookUp) > i ? valueMap.get(lookUp) : i;
                // as we find the one pair no need to check furher
                break;
            }
            valueMap.putIfAbsent(nums[i], i);
        }

        return result[0] == -1 ? new int[0] : result;
    }

    public static void main(String[] args) {
        check(new int[]{2, 7, 11, 15}, 9, new int[]{0, 1});
        check(new int[]{3, 2, 4}, 6, new int[]{1, 2});
        check(new int[]{3, 3}, 6, new int[]{0, 1});
        check(new int[]{-1, 5, 8, -4}, 4, new int[]{0, 1});
        check(new int[]{0, 4, 3, 0}, 0, new int[]{0, 3});
        check(new int[]{1, 2, 3}, 7, new int[]{});
        check(new int[]{5}, 10, new int[]{});
        check(new int[]{}, 0, new int[]{});
    }

    private static void check(int[] nums, int target, int[] expected) {
        int[] actual = twoSum(nums, target);
        System.out.println((java.util.Arrays.equals(actual, expected) ? "PASS " : "FAIL ")
                + java.util.Arrays.toString(nums) + " target=" + target
                + " expected " + java.util.Arrays.toString(expected)
                + ", got " + java.util.Arrays.toString(actual));
    }
}
