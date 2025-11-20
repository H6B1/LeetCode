package org.neetcode;

import org.neetcode.problems.*;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // ContainsDuplicate (EASY)
        System.out.println(ContainsDuplicate.hasDuplicate(new int[]{1, 2, 3, 4, 4}));
        // ValidAnagram (EASY)
        System.out.println(ValidAnagram.isAnagramHashMaps("racecar", "raceacr"));
        // TwoSum (EASY)
        System.out.println(Arrays.toString(TwoSum.twoSum(new int[]{2, 6, 5, 4}, 10)));
        // AnagramGroups (EASY)
        System.out.println(AnagramGroups.groupAnagrams(new String[]{"x"}));
        // TopKFrequentElement (MEDIUM)
        System.out.println(Arrays.toString(TopKFrequentElement.topKFrequent(new int[]{1, 2, 4, 3, 3, 3}, 2)));
        // EncodeandDecodeStrings (MEDIUM)
        String encoded = EncodeandDecodeStrings.encode(List.of(new String[]{"neet", "code", "love", "you"}));
        System.out.println(EncodeandDecodeStrings.decode(encoded));
        // Product of Array Except Self
        System.out.println(Arrays.toString(ProductsofArrayExceptSelf.productExceptSelf_v1(new int[]{1, 2, 4, 6})));
    }
}