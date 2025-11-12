package org.neetcode;

import org.neetcode.problems.*;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println(ContainsDuplicate.hasDuplicate(new int[]{1, 2, 3, 4, 4}));

        System.out.println(ValidAnagram.isAnagramHashMaps("racecar", "raceacr"));

        System.out.println(Arrays.toString(TwoSum.twoSum(new int[]{2, 6, 5, 4}, 10)));

        System.out.println(AnagramGroups.groupAnagrams(new String[]{"x"}));

        System.out.println(Arrays.toString(TopKFrequentElement.topKFrequent(new int[]{1, 2, 4, 3, 3, 3}, 2)));
    }
}