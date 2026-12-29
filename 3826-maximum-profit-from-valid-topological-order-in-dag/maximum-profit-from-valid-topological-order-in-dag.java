class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            prereq[v] |= (1 << u);
        }
        int totalStates = 1 << n;
        long[] dp = new long[totalStates];
        Arrays.fill(dp, -1L);
        dp[0] = 0L;
        for (int mask = 0; mask < totalStates; mask++) {
            if (dp[mask] == -1L) {
                continue;
            }
            int position = Integer.bitCount(mask) + 1;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0 && (mask & prereq[i]) == prereq[i]) {
                    int nextMask = mask | (1 << i);
                    long currentProfit = dp[mask] + (long) score[i] * position;
                    if (currentProfit > dp[nextMask]) {
                        dp[nextMask] = currentProfit;
                    }
                }
            }
        }
        return (int) dp[totalStates - 1];
    }
}
