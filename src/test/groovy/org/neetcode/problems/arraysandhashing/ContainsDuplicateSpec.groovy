package org.neetcode.problems.arraysandhashing


import spock.lang.Specification
import spock.lang.Unroll

class ContainsDuplicateSpec extends Specification {

    @Unroll
    def "hasDuplicate(#nums) == #expected"() {
        expect:
        // convert list literal to primitive int[] with "as int[]"
        ContainsDuplicate.hasDuplicate(nums as int[]) == expected

        where:
        nums            || expected
        []              || false
        [1]             || false
        [1, 1]          || true
        [1, 2, 3, 2]    || true
        [0, -1, -1]     || true
        [1, 2, 3, 4]    || false
        [1, 2, 3, 4, 4] || true
    }

    @Unroll
    def "hasDuplicateStream(#nums) == #expected"() {
        expect:
        ContainsDuplicate.hasDuplicateStream(nums as int[]) == expected

        where:
        nums         || expected
        []           || false
        [1]          || false
        [1, 1]       || true
        [1, 2, 3, 2] || true
        [0, -1, -1]  || true
        [1, 2, 3, 4] || false
    }
}