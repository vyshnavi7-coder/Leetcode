class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        int totalPyramids = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dp[i][j] = grid[i][j];
            }
        }

        for (int i = m - 2; i >= 0; i--) {
            for (int j = 1; j < n - 1; j++) {
                if (dp[i][j] == 1 && dp[i + 1][j] > 0 && dp[i + 1][j - 1] > 0 && dp[i + 1][j + 1] > 0) {
                    dp[i][j] = 1 + Math.min(dp[i + 1][j], Math.min(dp[i + 1][j - 1], dp[i + 1][j + 1]));
                    totalPyramids += dp[i][j] - 1;
                }
            }
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dp[i][j] = grid[i][j];
            }
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n - 1; j++) {
                if (dp[i][j] == 1 && dp[i - 1][j] > 0 && dp[i - 1][j - 1] > 0 && dp[i - 1][j + 1] > 0) {
                    dp[i][j] = 1 + Math.min(dp[i - 1][j], Math.min(dp[i - 1][j - 1], dp[i - 1][j + 1]));
                    totalPyramids += dp[i][j] - 1;
                }
            }
        }

        return totalPyramids;
    }
}
