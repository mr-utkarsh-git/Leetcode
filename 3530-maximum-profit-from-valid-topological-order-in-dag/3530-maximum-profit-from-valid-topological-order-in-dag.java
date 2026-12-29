
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            pre[v] |= (1 << u);
        }

        int total = 1 << n;

        int[] dp = new int[total];

        for (int i = 0; i < total; i++) {
            dp[i] = -1;
        }

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {
            if (dp[mask] == -1) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            for (int node = 0; node < n; node++) {
                if ((mask & (1 << node)) == 0 &&
                    (pre[node] & mask) == pre[node]) {

                    int nextMask = mask | (1 << node);

                    int profit = dp[mask] + score[node] * position;

                    dp[nextMask] = Math.max(dp[nextMask], profit);
                }
            }
        }

        return dp[total - 1];
    }
}
