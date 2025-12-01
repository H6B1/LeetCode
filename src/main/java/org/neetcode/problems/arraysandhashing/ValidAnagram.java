package org.neetcode.problems.arraysandhashing;

import java.util.HashMap;

public class ValidAnagram {
    public static boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> count = new HashMap<>();

        if (s.length() != t.length()) {
            return false;
        }

        for (char c : s.toCharArray()) {
            if (count.containsKey(c)) {
                count.put(c, count.get(c) + 1);
            } else {
                count.put(c, 1);
            }
        }

        for (char c : t.toCharArray()) {
            if (count.containsKey(c)) {
                count.put(c, count.get(c) - 1);
            }
        }

        return count.values().stream()
                .noneMatch(integer -> integer != 0);

    }

    public static boolean isAnagramHashMaps(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        HashMap<Character, Integer> countS = new HashMap<>();
        HashMap<Character, Integer> countT = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            countS.put(s.charAt(i), countS.getOrDefault(s.charAt(i),0) + 1);
            countT.put(t.charAt(i), countT.getOrDefault(t.charAt(i),0) + 1);
        }

        return countS.equals(countT);
    }
}
