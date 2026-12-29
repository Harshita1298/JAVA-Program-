import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] prerequisite = new int[n];

        for (int[] edge : edges) {
            prerequisite[edge[1]] |= (1 << edge[0]);
        }

        int total = 1 << n;

        int[] dp = new int[total];

        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                if ((mask & (1 << i)) != 0) {
                    continue;
                }

                if ((mask & prerequisite[i]) != prerequisite[i]) {
                    continue;
                }

                int newMask = mask | (1 << i);

                dp[newMask] = Math.max(
                    dp[newMask],
                    dp[mask] + score[i] * position
                );
            }
        }

        return dp[total - 1];
    }
}
