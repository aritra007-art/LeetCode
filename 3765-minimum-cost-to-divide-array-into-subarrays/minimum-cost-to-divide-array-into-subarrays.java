class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];
        
        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }
        
        // dp[i] = minimum cost to divide suffix nums[i..n-1]
        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[n] = 0;
        
        for (int i = n - 1; i >= 0; i--) {
            long suffixCost = prefixCost[n] - prefixCost[i];
            for (int j = i; j < n; j++) {
                long subarrayCost = prefixNums[j + 1] * (prefixCost[j + 1] - prefixCost[i]);
                long penalty = (long) k * suffixCost;
                dp[i] = Math.min(dp[i], subarrayCost + penalty + dp[j + 1]);
            }
        }
        
        return dp[0];
    }
}
