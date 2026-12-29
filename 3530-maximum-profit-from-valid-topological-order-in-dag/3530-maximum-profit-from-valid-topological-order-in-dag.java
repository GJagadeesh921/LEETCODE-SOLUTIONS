class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];

        for (int[] edge : edges) {
            int u = edge[0], v = edge[1];
            prereq[v] |= (1 << u);
        }

        int full = 1 << n;
        long[] dp = new long[full];
        java.util.Arrays.fill(dp, -1L);
        dp[0] = 0;

        for (int mask = 0; mask < full; mask++) {
            if (dp[mask] < 0) continue;

            int position = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {
                if ((mask & (1 << v)) != 0) continue;
                if ((prereq[v] & mask) != prereq[v]) continue;

                int newMask = mask | (1 << v);
                long profit = dp[mask] + (long) score[v] * position;

                if (profit > dp[newMask]) {
                    dp[newMask] = profit;
                }
            }
        }

        return (int) dp[full - 1];
    }
}