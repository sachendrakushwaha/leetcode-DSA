class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        return countUpright(grid, m, n) + countInverse(grid, m, n);
    }

    private int countUpright(int[][] grid, int m, int n) {
        int[][] dp = new int[m][n];
        int total = 0;

        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    dp[i][j] = 0;
                } else if (i == m - 1) {
                    dp[i][j] = 1;
                } else {
                    int left = (j > 0) ? dp[i + 1][j - 1] : 0;
                    int mid = dp[i + 1][j];
                    int right = (j + 1 < n) ? dp[i + 1][j + 1] : 0;
                    dp[i][j] = 1 + Math.min(left, Math.min(mid, right));
                    total += dp[i][j] - 1;
                }
            }
        }
        return total;
    }

    private int countInverse(int[][] grid, int m, int n) {
        int[][] dp = new int[m][n];
        int total = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    dp[i][j] = 0;
                } else if (i == 0) {
                    dp[i][j] = 1;
                } else {
                    int left = (j > 0) ? dp[i - 1][j - 1] : 0;
                    int mid = dp[i - 1][j];
                    int right = (j + 1 < n) ? dp[i - 1][j + 1] : 0;
                    dp[i][j] = 1 + Math.min(left, Math.min(mid, right));
                    total += dp[i][j] - 1;
                }
            }
        }
        return total;
    }
}
