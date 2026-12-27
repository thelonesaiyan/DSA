import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Problem 8: Group Anagrams
 * <p>
 * Group the words that are anagrams of each other. Words contain only
 * lowercase letters. The order of groups, and of words in a group, does
 * not matter.
 * <p>
 * [eat, tea, tan, ate, nat, bat]  ->  [eat, tea, ate], [tan, nat], [bat]
 * <p>
 * Goal: better than comparing every word with every other word.
 */
public class GroupAnagrams {

    static String generateKey(String s) {
        int[] charArray = new int[26];

        for (int i = 0; i < s.length(); i++) {
            int indexofChar = s.charAt(i) - 'a';
            charArray[indexofChar] = charArray[indexofChar] + 1;
        }

        StringBuilder key = new StringBuilder();
        for (int i = 0; i < 26; i++) {
            if (charArray[i] > 0) {
                char c = (char) (97 + i);
                key.append(c).append(charArray[i]);
            }
        }
        return key.toString();
    }

    static List<List<String>> groupAnagrams(String[] words) {
        /*
        Approach: I will create the key as a string but with their counts as well. like
        for eat it will be e1a1t1
        and for the other words I will check the count with the key if it matches then add in the list, else
        create a new key for that. also
        once that map is created I will traverse on the values, so I will get the expected results.
         */

        if (words.length < 1) {
            return new ArrayList<>();
        }

        Map<String, List<String>> resultMap = new HashMap<>();

        for (int i = 0; i < words.length; i++) {
            String key = generateKey(words[i]);
            resultMap.computeIfAbsent(key, v -> new ArrayList<>())
                    .add(words[i]);
        }

        return new ArrayList<>(resultMap.values());
    }

    public static void main(String[] args) {
        check(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"},
                "[[ate, eat, tea], [bat], [nat, tan]]");
        check(new String[]{"abc", "cba", "bac"}, "[[abc, bac, cba]]");
        check(new String[]{"a", "b", "c"}, "[[a], [b], [c]]");
        check(new String[]{"ab", "ab"}, "[[ab, ab]]");
        check(new String[]{"aab", "abb"}, "[[aab], [abb]]");
        check(new String[]{""}, "[[]]");
        check(new String[]{}, "[]");
    }

    private static void check(String[] words, String expected) {
        List<String> groups = new ArrayList<>();
        for (List<String> group : groupAnagrams(words)) {
            List<String> copy = new ArrayList<>(group);
            Collections.sort(copy);
            groups.add(copy.toString());
        }
        Collections.sort(groups);
        String actual = groups.toString();
        System.out.println((actual.equals(expected) ? "PASS " : "FAIL ")
                + Arrays.toString(words)
                + " expected " + expected + ", got " + actual);
    }
}
