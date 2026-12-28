import java.util.HashSet;
import java.util.Set;

/**
 * Problem 11: Longest Substring Without Repeating Characters
 * <p>
 * Return the length of the longest block of neighbouring characters in s
 * that has no repeated character.
 * <p>
 * "abcabcbb"  ->  3  ("abc")
 * <p>
 * Goal: O(n) time.
 */
public class LongestUniqueSubstring {

    static int lengthOfLongestSubstring(String s) {
        /*
        Approach : to reduce this extra task of traversing the same substring we can keep moving the substring for unqiueness.
i.e. we will keep the start and end of the unique substring, and move that start and end index based on the next values in the array, if unique we will move the end index, if not duplicate we will reduce the start till only unqiue values exist in the substring.
and after every changes in ith index we will compare it woth the maxSize to return the maxSize.
         */

        int left = 0;
        int maxSize = 0;
        Set<Character> unqiueCharSet = new HashSet<>();
        for (int right = 0; right < s.length(); right++) {
            if (unqiueCharSet.contains(s.charAt(right))) {
                while (unqiueCharSet.contains(s.charAt(right))) {
                    unqiueCharSet.remove(s.charAt(left));
                    left++;
                }
            }
            unqiueCharSet.add(s.charAt(right));
            int currSize = right - left + 1;
            maxSize = (currSize > maxSize) ? currSize : maxSize;
        }

        return maxSize;
    }

    public static void main(String[] args) {
        check("abcabcbb", 3);
        check("bbbbb", 1);
        check("pwwkew", 3);
        check("abba", 2);
        check("dvdf", 3);
        check("abcdef", 6);
        check(" ", 1);
        check("", 0);
    }

    private static void check(String s, int expected) {
        int actual = lengthOfLongestSubstring(s);
        System.out.println((actual == expected ? "PASS " : "FAIL ")
                + "\"" + s + "\""
                + " expected " + expected + ", got " + actual);
    }
}
