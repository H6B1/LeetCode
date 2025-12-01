package org.neetcode.problems.arraysandhashing;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class TopKFrequentElement {
    public static int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> counts = new HashMap<>();
        ArrayList<ArrayList<Integer>> buckets = new ArrayList<>();

        for (int num : nums) {
            counts.putIfAbsent(num, 0);
            counts.computeIfPresent(num, (n, f) -> f + 1);
//            counts.put(num, counts.getOrDefault(num, 0) + 1);
        }

        for (int i = 0; i <= nums.length; i++) {
            buckets.add(new ArrayList<>());
        }

        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            buckets.get(entry.getValue()).add(entry.getKey());
        }

        ArrayList<Integer> result = new ArrayList<>();
        for (int i = buckets.size() - 1; i >= 0 && result.size() < k; i++) {

            // TODO fix out of bound exc
            for (int j = 0; j < Math.min(buckets.get(i).size(), k - result.size()); j++) {
                result.add(buckets.get(i).get(j));
            }
        }

        return result.stream()
                .mapToInt(Integer::intValue)
                .toArray();
    }
}
