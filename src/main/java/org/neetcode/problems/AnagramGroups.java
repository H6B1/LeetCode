package org.neetcode.problems;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AnagramGroups {
    public static List<List<String>> groupAnagrams(String[] strs) {

        HashMap<HashMap<Character, Integer>, List<String>> output = new HashMap<>();
        HashMap<Character, Integer> counts;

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

    // TODO
//    public static List<List<String>> groupAnagramsCharArraysAsKey(String[] strs) {
//
//        Map<String, List<String>> res = new HashMap<>();
//
//        for (int i = 0; i < strs.length; i++) {
//
//            // fill count hashmap
//            counts = new HashMap<>();
//            for (int j = 0; j < strs[i].length(); j++) {
//                counts.put(strs[i].charAt(j), counts.getOrDefault(strs[i].charAt(j), 0) + 1);
//            }
//
//            output.putIfAbsent(counts, new ArrayList<>());
//            output.get(counts).add(strs[i]);
//        }
//
//        return output.values().stream().toList();
//    }

}