class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long totalCost = prefCost[n];
        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;

        for (int i = 1; i <= n; i++) {
            long base = prefNums[i] * prefCost[i] + (long) k * totalCost;
            long factor = prefNums[i] + k;

            for (int j = 0; j < i; j++) {
                long candidate = dp[j] + base - factor * prefCost[j];
                if (candidate < dp[i]) {
                    dp[i] = candidate;
                }
            }
        }

        return dp[n];
    }
}