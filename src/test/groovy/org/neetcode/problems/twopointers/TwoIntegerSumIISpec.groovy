package org.neetcode.problems.twopointers

import spock.lang.Specification
import spock.lang.Unroll

class TwoIntegerSumIISpec extends Specification {

    @Unroll
    def "Should return indices (1-indexed) of two numbers #expected, such that they add up to a #target"() {
        expect:
        TwoIntegerSumII.twoSum(input as int[], target) == expected as int[]

        where:
        input              || target || expected
        [1, 2, 3, 4]       || 3      || [1, 2]
        [1, 2, 3, 4]       || 7      || [3, 4]
        [1, 2, 3, 4, 5, 6] || 7      || [1, 6]

    }
}
