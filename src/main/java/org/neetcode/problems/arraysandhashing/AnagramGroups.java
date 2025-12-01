package org.neetcode.problems.arraysandhashing;

import java.util.*;

public class AnagramGroups {
    public static List<List<String>> groupAnagrams(String[] strs) {

        Map<Map<Character, Integer>, List<String>> output = new HashMap<>();
        Map<Character, Integer> counts;

        for (int i = 0; i < strs.length; i++) {

            // fill count hashmap
            counts = new HashMap<>();
            for (int j = 0; j < strs[i].length(); j++) {
                counts.put(strs[i].charAt(j), counts.getOrDefault(strs[i].charAt(j), 0) + 1);
            }

            output.putIfAbsent(counts, new ArrayList<>());
            output.get(counts).add(strs[i]);
        }

        return output.values().stream().toList();
    }

    public static List<List<String>> groupAnagramsCharArraysAsKey(String[] strs) {

        Map<String, List<String>> output = new HashMap<>();

        for (String s : strs) {
            // alphabet letters
            int[] count = new int[26];

            for (char c : s.toCharArray()){
                count[c - 'a'] ++;
            }

            String key = Arrays.toString(count);
            output.putIfAbsent(key, new ArrayList<>());
            output.get(key).add(s);
        }

        // return output.values().stream().toList();
        return new ArrayList<>(output.values());
    }
}