import java.util.*;

class Solution {
    private String s1, s2;
    private int len1, len2;
    private Map<Long, Boolean> memo = new HashMap<>();

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.len1 = s1.length();
        this.len2 = s2.length();
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == len1 && j == len2) {
            return diff == 0;
        }

        long key = ((long) i * 100000L + j) * 100000L + (diff + 20000);
        Boolean cached = memo.get(key);
        if (cached != null) {
            return cached;
        }

        boolean result = false;

        if (diff > 0) {
            if (j < len2) {
                if (Character.isDigit(s2.charAt(j))) {
                    for (int[] num : getNumbers(s2, j)) {
                        if (dfs(i, num[1], diff - num[0])) {
                            result = true;
                            break;
                        }
                    }
                } else {
                    result = dfs(i, j + 1, diff - 1);
                }
            }
        } else if (diff < 0) {
            if (i < len1) {
                if (Character.isDigit(s1.charAt(i))) {
                    for (int[] num : getNumbers(s1, i)) {
                        if (dfs(num[1], j, diff + num[0])) {
                            result = true;
                            break;
                        }
                    }
                } else {
                    result = dfs(i + 1, j, diff + 1);
                }
            }
        } else {
            if (i < len1 && j < len2) {
                boolean isDigit1 = Character.isDigit(s1.charAt(i));
                boolean isDigit2 = Character.isDigit(s2.charAt(j));

                if (isDigit1 && isDigit2) {
                    outer:
                    for (int[] n1 : getNumbers(s1, i)) {
                        for (int[] n2 : getNumbers(s2, j)) {
                            if (dfs(n1[1], n2[1], n1[0] - n2[0])) {
                                result = true;
                                break outer;
                            }
                        }
                    }
                } else if (!isDigit1 && !isDigit2) {
                    if (s1.charAt(i) == s2.charAt(j)) {
                        result = dfs(i + 1, j + 1, 0);
                    }
                } else if (isDigit1) {
                    for (int[] n1 : getNumbers(s1, i)) {
                        if (dfs(n1[1], j + 1, n1[0] - 1)) {
                            result = true;
                            break;
                        }
                    }
                } else {
                    for (int[] n2 : getNumbers(s2, j)) {
                        if (dfs(i + 1, n2[1], 1 - n2[0])) {
                            result = true;
                            break;
                        }
                    }
                }
            }
        }

        memo.put(key, result);
        return result;
    }

    private List<int[]> getNumbers(String s, int idx) {
        List<int[]> result = new ArrayList<>();
        int val = 0;
        for (int len = 1; len <= 3 && idx + len - 1 < s.length() && Character.isDigit(s.charAt(idx + len - 1)); len++) {
            val = val * 10 + (s.charAt(idx + len - 1) - '0');
            result.add(new int[]{val, idx + len});
        }
        return result;
    }
}