import java.util.*;

class Solution {
    public List<String> removeInvalidParentheses(String s) {
        Set<String> result = new HashSet<>();

        int removeLeft = 0, removeRight = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') {
                removeLeft++;
            } else if (c == ')') {
                if (removeLeft > 0) {
                    removeLeft--;
                } else {
                    removeRight++;
                }
            }
        }

        backtrack(s, 0, removeLeft, removeRight, new StringBuilder(), result);

        return new ArrayList<>(result);
    }

    private void backtrack(String s, int index, int removeLeft, int removeRight,
                           StringBuilder path, Set<String> result) {
        if (index == s.length()) {
            if (removeLeft == 0 && removeRight == 0 && isValid(path.toString())) {
                result.add(path.toString());
            }
            return;
        }

        char c = s.charAt(index);
        int len = path.length();

        if (c == '(' && removeLeft > 0) {
            backtrack(s, index + 1, removeLeft - 1, removeRight, path, result);
        }
        if (c == ')' && removeRight > 0) {
            backtrack(s, index + 1, removeLeft, removeRight - 1, path, result);
        }

        path.append(c);
        backtrack(s, index + 1, removeLeft, removeRight, path, result);
        path.setLength(len);
    }

    private boolean isValid(String s) {
        int balance = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') balance++;
            else if (c == ')') {
                balance--;
                if (balance < 0) return false;
            }
        }
        return balance == 0;
    }
}