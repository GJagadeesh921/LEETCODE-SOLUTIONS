import java.util.*;

class Solution {
    public List<String> addOperators(String num, int target) {
        List<String> result = new ArrayList<>();
        if (num.length() == 0) return result;

        backtrack(result, new StringBuilder(), num, target, 0, 0L, 0L);

        return result;
    }

    private void backtrack(List<String> result, StringBuilder path, String num, int target,
                           int pos, long currentValue, long lastOperand) {
        if (pos == num.length()) {
            if (currentValue == target) {
                result.add(path.toString());
            }
            return;
        }

        for (int i = pos; i < num.length(); i++) {
            if (i > pos && num.charAt(pos) == '0') {
                break;
            }

            String numStr = num.substring(pos, i + 1);
            long numValue = Long.parseLong(numStr);

            int len = path.length();

            if (pos == 0) {
                path.append(numStr);
                backtrack(result, path, num, target, i + 1, numValue, numValue);
                path.setLength(len);
            } else {
                path.append('+').append(numStr);
                backtrack(result, path, num, target, i + 1, currentValue + numValue, numValue);
                path.setLength(len);

                path.append('-').append(numStr);
                backtrack(result, path, num, target, i + 1, currentValue - numValue, -numValue);
                path.setLength(len);

                path.append('*').append(numStr);
                backtrack(result, path, num, target, i + 1,
                        currentValue - lastOperand + lastOperand * numValue, lastOperand * numValue);
                path.setLength(len);
            }
        }
    }
}