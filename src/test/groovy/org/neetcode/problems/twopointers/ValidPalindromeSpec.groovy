package org.neetcode.problems.twopointers

import spock.lang.Specification
import spock.lang.Unroll

class ValidPalindromeSpec extends Specification {

    @Unroll
    def "Should verify if #input is a palindrome and return #expected"() {
        expect:
        ValidPalindrome.isPalindrome(input) == expected

        where:
        input                          || expected
        "Was it a car or a cat I saw?" || true
        "tab a cat"                    || false
    }
}
