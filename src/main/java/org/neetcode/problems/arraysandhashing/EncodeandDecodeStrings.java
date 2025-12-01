package org.neetcode.problems.arraysandhashing;

import java.util.ArrayList;
import java.util.List;

public class EncodeandDecodeStrings {

    public static String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();

        for (String s : strs) {
            sb.append(s.length());
            sb.append(":");
            sb.append(s);
        }

        return sb.toString();
    }

    public static List<String> decode(String str) {
        List<String> output = new ArrayList<>();
        StringBuilder sb = new StringBuilder(str);

        int stringLength = 0;
        int separatorIndex = 0;

        while (!sb.isEmpty()) {
            separatorIndex = sb.indexOf(":");
            stringLength = Integer.parseInt(sb.substring(0,separatorIndex));

            output.add(sb.substring(separatorIndex + 1, separatorIndex + 1 + stringLength));

            sb.delete(0, separatorIndex + 1 + stringLength);
        }

        return output;
    }
}
