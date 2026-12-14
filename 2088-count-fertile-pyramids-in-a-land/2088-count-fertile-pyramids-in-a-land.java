class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length, n = grid[0].length;

        int total = countShape(grid, m, n, false);
        total += countShape(grid, m, n, true);

        return total;
    }

    private int countShape(int[][] grid, int m, int n, boolean inverse) {
        int[][] dp = new int[m][n];
        int total = 0;

        if (!inverse) {
            for (int i = m - 1; i >= 0; i--) {
                for (int j = 0; j < n; j++) {
                    if (grid[i][j] == 0) {
                        dp[i][j] = 0;
                    } else if (i == m - 1 || j == 0 || j == n - 1) {
                        dp[i][j] = 1;
                    } else {
                        dp[i][j] = Math.min(dp[i + 1][j - 1], Math.min(dp[i + 1][j], dp[i + 1][j + 1])) + 1;
                    }
                    total += Math.max(0, dp[i][j] - 1);
                }
            }
        } else {
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (grid[i][j] == 0) {
                        dp[i][j] = 0;
                    } else if (i == 0 || j == 0 || j == n - 1) {
                        dp[i][j] = 1;
                    } else {
                        dp[i][j] = Math.min(dp[i - 1][j - 1], Math.min(dp[i - 1][j], dp[i - 1][j + 1])) + 1;
                    }
                    total += Math.max(0, dp[i][j] - 1);
                }
            }
        }

        return total;
    }
}