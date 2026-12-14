class Solution {
    public int countPyramids(int[][] grid) {
        return count(grid) + count(invert(grid));
    }

    private int count(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[][] dp = new int[m][n];
        int res = 0;

        for (int i = m - 1; i >= 0; --i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 0) continue;

                dp[i][j] = 1;

                if (i < m - 1 && j > 0 && j < n - 1) {
                    dp[i][j] += Math.min(
                        dp[i + 1][j],
                        Math.min(dp[i + 1][j - 1], dp[i + 1][j + 1])
                    );
                }

                res += dp[i][j] - 1;
            }
        }

        return res;
    }

    private int[][] invert(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[][] rev = new int[m][n];

        for (int i = 0; i < m; i++) {
            rev[i] = grid[m - 1 - i].clone();
        }

        return rev;
    }
}
