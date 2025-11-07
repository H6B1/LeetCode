package org.neetcode;

import org.neetcode.problems.ContainsDuplicate;
import org.neetcode.problems.ValidAnagram;

public class Main {
    public static void main(String[] args) {
        System.out.printf("Hello and welcome!");

        System.out.println(ContainsDuplicate.hasDuplicate(new int[]{1, 2, 3, 4, 4}));

        System.out.println(ValidAnagram.isAnagramHashMaps("racecar", "raceacr"));
    }
}