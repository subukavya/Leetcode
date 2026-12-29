class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];
        for (int[] edge : edges) {
            prereq[edge[1]] |= (1 << edge[0]);
        }

        int totalMasks = 1 << n;
        int[] dp = new int[totalMasks];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {
            if (dp[mask] == -1) {
                continue;
            }
            int pos = Integer.bitCount(mask) + 1;

            for (int node = 0; node < n; node++) {
                if ((mask & (1 << node)) == 0 && (mask & prereq[node]) == prereq[node]) {
                    int nextMask = mask | (1 << node);
                    dp[nextMask] = Math.max(dp[nextMask], dp[mask] + score[node] * pos);
                }
            }
        }

        return dp[totalMasks - 1];
    }
}