package org.neetcode.problems.arraysandhashing

import spock.lang.Specification
import spock.lang.Unroll

class ProductsofArrayExceptSelfSpec extends Specification {

    @Unroll
    def "should calculate products of all elements except self for array #input"() {
        expect:
        ProductsofArrayExceptSelf.productExceptSelf_v2(input as int[]) == expected as int[]

        where:
        input            || expected
        [1, 2, 4, 6]     || [48, 24, 12, 8]
        [-1, 0, 1, 2, 3] || [0, -6, 0, 0, 0]
    }
}