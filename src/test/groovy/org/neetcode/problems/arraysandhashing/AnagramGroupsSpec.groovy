package org.neetcode.problems.arraysandhashing


import spock.lang.Specification
import spock.lang.Unroll

class AnagramGroupsSpec extends Specification {

    @Unroll
    def "Should group strings (#input) into anagrams groups #expected using 'groupAnagrams'"() {
        expect:
        toSetOfSets(AnagramGroups.groupAnagrams(input as String[])) == toSetOfSets(expected)

        where:
        input                                         || expected
        ["x"]                                         || [["x"]]
        ["act", "pots", "tops", "cat", "stop", "hat"] || [["hat"], ["act", "cat"], ["stop", "pots", "tops"]]
        [""]                                          || [[""]]
    }


    @Unroll
    def "Should group strings (#input) into anagrams groups #expected using 'groupAnagramsCharArraysAsKey'"() {
        expect:
        toSetOfSets(AnagramGroups.groupAnagramsCharArraysAsKey(input as String[])) == toSetOfSets(expected)

        where:
        input                                         || expected
        ["x"]                                         || [["x"]]
        ["act", "pots", "tops", "cat", "stop", "hat"] || [["hat"], ["act", "cat"], ["stop", "pots", "tops"]]
        [""]                                          || [[""]]
    }

    private static Set<Set<String>> toSetOfSets(List<List<String>> groups) {
        if (groups == null) {
            return null
        }
        groups.collect { new HashSet<>(it) } as Set
    }
}
