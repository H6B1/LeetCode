package org.neetcode.problems.arraysandhashing;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {
    public static boolean hasDuplicate(int[] nums) {
        Set<Integer> count = new HashSet<>();

        for(int num : nums) {
            if (count.contains(num)) {
                return true;
            }
            count.add(num);
        }
        return false;
    }

    public static boolean hasDuplicateStream(int[] nums) {
        return Arrays.stream(nums).distinct().count() < nums.length;
    }
}
