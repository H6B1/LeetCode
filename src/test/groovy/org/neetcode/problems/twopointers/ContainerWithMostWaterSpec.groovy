package org.neetcode.problems.twopointers

import spock.lang.Specification
import spock.lang.Unroll

class ContainerWithMostWaterSpec extends Specification {
    @Unroll
    def "should return #expected as maximum amount of water in a container can store from the given input #input"() {
        expect:
        ContainerWithMostWater.maxArea(input as int[]) == expected

        where:
        input                    || expected
        [1, 7, 2, 5, 4, 7, 3, 6] || 36
        [2, 3, 4, 5, 4, 3, 2]    || 12
        [2, 2, 2]                || 4
    }
}
