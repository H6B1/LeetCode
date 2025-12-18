package org.neetcode.problems.arraysandhashing

import spock.lang.Specification
import spock.lang.Unroll


class TopKFrequentElementSpec extends Specification {
    @Unroll
    def "should return top #k frequent elements from #input"() {
        expect:
        TopKFrequentElement.topKFrequent(input as int[], k) == expected as int[]
        where:
        input                       | k || expected
        [1, 1, 1, 2, 2, 2, 3, 3, 3] | 3 || [1, 2, 3]
        [1, 2, 4, 3, 3, 4, 3]       | 2 || [3, 4]
        [1, 2, 2, 3, 3, 3]          | 2 || [3, 2]
        [7, 7]                      | 1 || [7]
        [1, 2]                      | 2 || [1, 2]
    }
}