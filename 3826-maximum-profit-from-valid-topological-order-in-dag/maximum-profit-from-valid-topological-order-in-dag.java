class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int maxMask = 1 << n;
        
        // need[v] stores a bitmask of all prerequisite nodes u that must come before v
        int[] need = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            need[v] |= (1 << u);
        }

        // dp[mask] = max profit achievable after placing the subset of nodes in mask
        int[] dp = new int[maxMask];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < maxMask; mask++) {
            if (dp[mask] == -1) continue;

            // 1-based position for the next node to be placed
            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {
                // Skip if node i is already in the current subset
                if ((mask & (1 << i)) != 0) continue;

                // Check if all prerequisites of node i are already in mask
                if ((mask & need[i]) == need[i]) {
                    int nextMask = mask | (1 << i);
                    dp[nextMask] = Math.max(dp[nextMask], dp[mask] + score[i] * pos);
                }
            }
        }

        return dp[maxMask - 1];
    }
}
