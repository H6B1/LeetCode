package org.neetcode.problems.arraysandhashing

import spock.lang.Specification
import spock.lang.Unroll

class EncodeandDecodeStringsSpec extends Specification {

    @Unroll
    def "should encode and decode '#input' strings correctly"() {
        given: "a list of strings to encode"
        List<String> strs = input

        when: "the strings are encoded and then decoded"
        String encoded = EncodeandDecodeStrings.encode(strs)
        List<String> decoded = EncodeandDecodeStrings.decode(encoded)

        then: "the decoded result should match the original input"
        decoded == input

        where:
        input                           || expected
        ["neet", "code", "love", "you"] || ["neet", "code", "love", "you"]
        ["we", "say", ":", "yes"]       || ["we", "say", ":", "yes"]
    }
}