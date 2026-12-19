import java.util.*;

class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> result = new ArrayList<>();

        if (s.length() < 4 || s.length() > 12) {
            return result;
        }

        backtrack(s, 0, 0, new StringBuilder(), result);
        return result;
    }

    private void backtrack(String s, int index, int parts,
                           StringBuilder current, List<String> result) {

        if (parts == 4) {
            if (index == s.length()) {
                result.add(current.toString());
            }
            return;
        }

        for (int len = 1; len <= 3 && index + len <= s.length(); len++) {

            String segment = s.substring(index, index + len);

            if (segment.length() > 1 && segment.charAt(0) == '0') {
                break;
            }

            int num = Integer.parseInt(segment);

            if (num > 255) {
                break;
            }

            int oldLength = current.length();

            if (parts > 0) {
                current.append(".");
            }

            current.append(segment);

            backtrack(s, index + len, parts + 1, current, result);

            current.setLength(oldLength);
        }
    }
}
