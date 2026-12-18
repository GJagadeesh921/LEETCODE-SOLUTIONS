class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] P = new long[n];
        long[] C = new long[n + 1];

        P[0] = nums[0];
        for (int i = 1; i < n; i++) P[i] = P[i - 1] + nums[i];

        for (int i = 0; i < n; i++) C[i + 1] = C[i] + cost[i];

        long totalCost = C[n];

        long[] dp2 = new long[n + 1];
        dp2[n] = 0;

        for (int l = n - 1; l >= 0; l--) {
            long best = Long.MAX_VALUE;
            for (int r = l; r < n; r++) {
                long cs = C[r + 1] - C[l];
                long suffixAfter = totalCost - C[r + 1];
                long term = (P[r] + k) * cs + dp2[r + 1] + (long) k * suffixAfter;
                if (term < best) best = term;
            }
            dp2[l] = best;
        }

        return dp2[0];
    }
}