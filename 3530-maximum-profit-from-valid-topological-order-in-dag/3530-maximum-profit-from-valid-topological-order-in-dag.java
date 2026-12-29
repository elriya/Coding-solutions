import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereqMask = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            prereqMask[v] |= (1 << u);
        }

        int fullMask = 1 << n;
        int[] dp = new int[fullMask];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < fullMask; mask++) {
            if (dp[mask] < 0) {
                continue;
            }
            int nextPos = Integer.bitCount(mask) + 1;
            int currentProfit = dp[mask];

            for (int v = 0; v < n; v++) {
                int bit = 1 << v;
                if ((mask & bit) == 0 && (mask & prereqMask[v]) == prereqMask[v]) {
                    int nextMask = mask | bit;
                    int candidate = currentProfit + score[v] * nextPos;
                    if (candidate > dp[nextMask]) {
                        dp[nextMask] = candidate;
                    }
                }
            }
        }

        return dp[fullMask - 1];
    }
}