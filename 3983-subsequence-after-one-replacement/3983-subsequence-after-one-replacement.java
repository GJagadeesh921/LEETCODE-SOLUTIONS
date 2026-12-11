class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        int INF = m + 1;

        int[] prefix = new int[n + 1];
        prefix[0] = 0;
        int j = 0;
        boolean failed = false;
        for (int i = 0; i < n; i++) {
            if (failed) { prefix[i + 1] = INF; continue; }
            while (j < m && t.charAt(j) != s.charAt(i)) j++;
            if (j < m) {
                prefix[i + 1] = j + 1;
                j++;
            } else {
                prefix[i + 1] = INF;
                failed = true;
            }
        }

        int[] suffix = new int[n + 1];
        suffix[n] = 0;
        j = m - 1;
        failed = false;
        for (int i = n - 1; i >= 0; i--) {
            if (failed) { suffix[i] = INF; continue; }
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            if (j >= 0) {
                suffix[i] = m - j;
                j--;
            } else {
                suffix[i] = INF;
                failed = true;
            }
        }

        if (prefix[n] <= m) return true;

        for (int i = 0; i < n; i++) {
            if (prefix[i] + suffix[i + 1] < m) return true;
        }

        return false;
    }
}