class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int dp[] = new int[n+1];

        dp[0] = 0;
        dp[1]=0;
        for(int i=2;i<n+1;i++){
            int inc = dp[i-2] + cost[i-2];
            int exc = dp[i-1] + cost[i-1];

            dp[i] = Math.min(inc,exc);
        }

        return dp[n];
    }
}
