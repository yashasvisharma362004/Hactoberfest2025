class Solution {
    public int helper(int prices[], int idx, int buy, int cap, int n, int dp[][][]) {
        // base cases
        if (idx == n || cap == 0) return 0;

        if (dp[idx][buy][cap] != -1) return dp[idx][buy][cap];

        int profit = 0;
        if (buy == 1) {
            profit = Math.max(
                -prices[idx] + helper(prices, idx + 1, 0, cap, n, dp), // buy
                0 + helper(prices, idx + 1, 1, cap, n, dp)             // skip
            );
        } else {
            profit = Math.max(
                prices[idx] + helper(prices, idx + 1, 1, cap - 1, n, dp), // sell
                0 + helper(prices, idx + 1, 0, cap, n, dp)                // skip
            );
        }

        return dp[idx][buy][cap] = profit;
    }

    public int maxProfit(int[] prices) {
        int n = prices.length;
        int cap = 2; // number of transactions allowed
        int dp[][][] = new int[n][2][cap + 1];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 2; j++) {
                for (int k = 0; k <= cap; k++) {
                    dp[i][j][k] = -1;
                }
            }
        }

        return helper(prices, 0, 1, cap, n, dp);
    }
}
