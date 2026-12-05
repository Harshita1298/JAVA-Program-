class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();

        for (char ch : s.toCharArray()) {
            if (stack.length() > 0) {
                char top = stack.charAt(stack.length() - 1);

                if (isConsecutive(top, ch)) {
                    stack.deleteCharAt(stack.length() - 1);
                    continue;
                }
            }
            stack.append(ch);
        }

        return stack.toString();
    }

    private boolean isConsecutive(char a, char b) {
        return Math.abs(a - b) == 1 ||
               (a == 'a' && b == 'z') ||
               (a == 'z' && b == 'a');
    }
}
