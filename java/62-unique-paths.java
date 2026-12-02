class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                dp[i][j] = getValue(i - 1, j, m, n, dp) + getValue(i, j - 1, m, n, dp);
            }
        }
        return Math.max(1, dp[m - 1][n - 1]);
    }
    private int getValue (int i, int j, int m, int n, int[][] dp) {
        if (i < m && i >= 0 && j < n && j >= 0) {
            return Math.max(1, dp[i][j]);
        }
        return 0;
    }
}