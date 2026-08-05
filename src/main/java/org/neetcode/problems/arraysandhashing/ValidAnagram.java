package org.neetcode.problems.arraysandhashing;

import java.util.Arrays;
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

    public static boolean isAnagramHashMap(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        HashMap<Character, Integer> count = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            count.put(s.charAt(i), count.getOrDefault(s.charAt(i), 0) + 1);
            count.put(t.charAt(i), count.getOrDefault(t.charAt(i), 0) - 1);
        }

        return count.values().stream().allMatch(i -> i == 0);
    }

    public static boolean isAnagramHashMaps(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        HashMap<Character, Integer> countS = new HashMap<>();
        HashMap<Character, Integer> countT = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            countS.put(s.charAt(i), countS.getOrDefault(s.charAt(i), 0) + 1);
            countT.put(t.charAt(i), countT.getOrDefault(t.charAt(i), 0) + 1);
        }

        return countS.equals(countT);
    }


    public static boolean isAnagramArray(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int count[] = new int[26];
        for (int i = 0; i < s.length(); i++) { // s.length() == t.length()
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }
        // option 1
        // for (int i : count) { if (i != 0) return false; }
        // return true;
        // option 2
        // return Arrays.stream(count).filter(i -> i != 0).findAny().isEmpty();
        // option 3
        return Arrays.stream(count).allMatch(i -> i == 0) ;
    }
}
