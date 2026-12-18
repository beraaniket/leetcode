class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        int[] prefixNums = new int[n];
        int[] prefixCost = new int[n];

        prefixNums[0] = nums[0];
        prefixCost[0] = cost[0];

        for(int i = 1; i < n; i++){
            prefixNums[i] = prefixNums[i - 1] + nums[i];
            prefixCost[i] = prefixCost[i - 1] + cost[i];
        }

        long[] dp = new long[1001];
        dp[n] = 0;

        for(int l = n - 1; l >= 0; l--){
            long costBeforeStart = (l > 0) ? prefixCost[l - 1] : 0;
            long remainingCostSum = prefixCost[n - 1] - costBeforeStart;

            long best = Long.MAX_VALUE;

            for(int r = l; r < n; r++){
                long subArrayCostSum = prefixCost[r] - costBeforeStart;

                long currSubArrayCost = (prefixNums[r] * subArrayCostSum) + (k * remainingCostSum);

                best = Math.min(best, currSubArrayCost + dp[r + 1]);
            }
            dp[l] = best;
        }
        return dp[0];
    }
    /*
    private long solve(int l,int n, int k, int[] prefixNums, int[] prefixCost){
        if(l == n) return 0;
        long best = Long.MAX_VALUE;

        long costBeforeStart = (l > 0) ? prefixCost[l - 1] : 0;
        long remainingCostSum = prefixCost[n - 1] - costBeforeStart;

        for(int r = l; r < n; r++){
            long subArrayCostSum = prefixCost[r] - costBeforeStart;

            long currSubArrayCost = (prefixNums[r] * subArrayCostSum) + (k * remainingCostSum);

            best = Math.min(best, currSubArrayCost + solve(r + 1, n, k, prefixNums, prefixCost));
        }
        return best;
    }
    */
}