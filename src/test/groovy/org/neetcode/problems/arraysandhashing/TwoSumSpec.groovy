package org.neetcode.problems.arraysandhashing

import spock.lang.Specification
import spock.lang.Unroll

class TwoSumSpec extends Specification {

    @Unroll
    def "should find two numbers that add up to #target in #input"() {
        expect:
        TwoSum.twoSum(input as int[], target) == expected as int[]
        where:
        input        | target || expected
        [2, 6, 5, 4] | 10     || [1, 3]
        [3, 4, 5, 6] | 7      || [0, 1]
        [4, 5, 6]    | 10     || [0, 2]
        [5, 5]       | 10     || [0, 1]
    }
}