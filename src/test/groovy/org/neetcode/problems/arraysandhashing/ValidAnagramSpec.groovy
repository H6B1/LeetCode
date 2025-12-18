package org.neetcode.problems.arraysandhashing

import spock.lang.Specification
import spock.lang.Unroll


class ValidAnagramSpec extends Specification {
    @Unroll
    def "should validate if #input_one and #input_two are anagrams"() {
        expect:
        ValidAnagram.isAnagramHashMaps(input_one, input_two) == expected
        where:
        input_one | input_two || expected
        "racecar" | "raceacr" || true
        "jar"     | "jam"     || false
    }
}