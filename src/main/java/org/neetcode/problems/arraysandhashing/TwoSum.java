package org.neetcode.problems.arraysandhashing;

import java.util.HashMap;

public class TwoSum {
    static public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> numsIndex = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            numsIndex.put(nums[i], i);
        }

        for (int i = 0; i < nums.length; i++) {
            int difference = target - nums[i];

            if (numsIndex.containsKey(difference)){
            // there is always a pair in array
                return new int[] {i, numsIndex.get(difference)};
            }
        }
        return null;
    }
}
