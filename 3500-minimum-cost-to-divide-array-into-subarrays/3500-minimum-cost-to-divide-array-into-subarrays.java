
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefixNum = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNum[i + 1] = prefixNum[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long totalCost = prefixCost[n];

        long[] dp = new long[n + 1];
        long INF = Long.MAX_VALUE / 2;

        for (int i = 1; i <= n; i++) {
            dp[i] = INF;

            for (int j = 0; j < i; j++) {
                long current = dp[j]
                        + prefixNum[i] * (prefixCost[i] - prefixCost[j]);

                if (i < n) {
                    current += (long) k * (totalCost - prefixCost[i]);
                }

                dp[i] = Math.min(dp[i], current);
            }
        }

        return dp[n] + (long) k * totalCost;
    }
}
