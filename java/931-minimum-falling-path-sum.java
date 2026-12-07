class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        int[][] dp = new int[n][m];
        for (int j = 0; j < m; ++j) {
            dp[0][j] = matrix[0][j];
        }


        for (int row = 0; row < n - 1; ++row) {
            for (int j = 0; j < m; ++j) {
                dp[row + 1][j] = Integer.MAX_VALUE;
            }

            for (int col = 0; col < m; ++col) {
                int curr = dp[row][col];
                if (col > 0) {
                    dp[row + 1][col - 1] = Math.min(dp[row + 1][col - 1], curr + matrix[row + 1][col - 1]);
                }
                dp[row + 1][col] = Math.min(dp[row + 1][col], curr + matrix[row + 1][col]);
                if (col < m - 1) {
                    dp[row + 1][col + 1] = Math.min(dp[row + 1][col + 1], curr + matrix[row + 1][col + 1]);
                }
            }
        }
        int min = Integer.MAX_VALUE;
        for (int j = 0; j < m; ++j) {
            min = Math.min(min, dp[n - 1][j]);
        }
        return min;
    }
}