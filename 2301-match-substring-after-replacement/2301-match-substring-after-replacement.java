class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canMap = new boolean[128][128];

        for (char[] mapping : mappings) {
            canMap[mapping[0]][mapping[1]] = true;
        }

        int n = s.length(), m = sub.length();

        for (int i = 0; i + m <= n; i++) {
            boolean valid = true;

            for (int j = 0; j < m; j++) {
                char subChar = sub.charAt(j);
                char sChar = s.charAt(i + j);

                if (subChar != sChar && !canMap[subChar][sChar]) {
                    valid = false;
                    break;
                }
            }

            if (valid) return true;
        }

        return false;
    }
}