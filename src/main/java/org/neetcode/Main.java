package org.neetcode;

import org.neetcode.problems.AnagramGroups;
import org.neetcode.problems.ContainsDuplicate;
import org.neetcode.problems.TwoSum;
import org.neetcode.problems.ValidAnagram;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.printf("Hello and welcome!");

        System.out.println(ContainsDuplicate.hasDuplicate(new int[]{1, 2, 3, 4, 4}));

        System.out.println(ValidAnagram.isAnagramHashMaps("racecar", "raceacr"));

        System.out.println(Arrays.toString(TwoSum.twoSum(new int[]{2, 6, 5, 4}, 10)));

        System.out.println(AnagramGroups.groupAnagrams(new String[]{"x"}));
    }
}