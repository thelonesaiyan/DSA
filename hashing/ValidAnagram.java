import java.util.HashMap;
import java.util.Map;

/**
 * Problem 7: Valid Anagram
 * <p>
 * Return true if t is a rearrangement of s: the same characters, each
 * appearing the same number of times. Case matters.
 * <p>
 * "listen", "silent"  ->  true
 * "rat", "car"        ->  false
 * <p>
 * Goal: O(n) time. No sorting.
 */
public class ValidAnagram {

    static boolean isAnagram(String s, String t) {
        /*
        Approach: We will create a map with key as the chars in the string s, and value will be theirs counts,
        we will then loop over the second array if any char is missing in the map for that string t, we will return false,
        or also if the count of that char is 0 then also it is a failure, if the match is done we will reduce the count from the map.
         */
        // as length is not same it is never a anagram
        if (s == null || t == null || s.length() != t.length()) {
            return false;
        }

        Map<Character, Integer> charCountMap = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            if (charCountMap.containsKey(s.charAt(i))) {
                int updatedCount = charCountMap.get(s.charAt(i)) + 1;
                charCountMap.put(s.charAt(i), updatedCount);
            } else {
                charCountMap.put(s.charAt(i), 1);
            }
        }

        for (int i = 0; i < t.length(); i++) {
            if (charCountMap.containsKey(t.charAt(i))) {
                if (charCountMap.get(t.charAt(i)) <= 0) {
                    return false;
                }
                int updatedCount = charCountMap.get(t.charAt(i)) - 1;
                charCountMap.put(t.charAt(i), updatedCount);
            } else {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        check("listen", "silent", true);
        check("anagram", "nagaram", true);
        check("rat", "car", false);
        check("aab", "abb", false);
        check("ab", "abc", false);
        check("abc", "ab", false);
        check("Ab", "ab", false);
        check("", "", true);
        check(null, null, false);
        check("  ", "  ", true);
        check(" ", "\t", false);
    }

    private static void check(String s, String t, boolean expected) {
        boolean actual = isAnagram(s, t);
        System.out.println((actual == expected ? "PASS " : "FAIL ")
                + "\"" + s + "\", \"" + t + "\""
                + " expected " + expected + ", got " + actual);
    }
}
