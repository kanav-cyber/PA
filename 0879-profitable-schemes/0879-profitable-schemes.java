class Solution {
    public int profitableSchemes(int n, int minProfit, int[] group, int[] profit) {
        int m = group.length;
        int MOD = 1000000007;
        int[][][] dp = new int[m+1][n+1][minProfit+1];
        for(int j = 0; j <= n; j++){
            dp[0][j][0] = 1;
        }
        for(int i = 1; i <= m; i++){
            int people = group[i-1];
            int earned = profit[i-1];
            for(int j = 0; j <= n; j++){
                for(int k = 0; k <= minProfit; k++){
                    dp[i][j][k] = dp[i-1][j][k];
                    if(j >= people){
                        int prevProfit = Math.max(0, k-earned);
                        dp[i][j][k] = (
                            dp[i][j][k] +
                            dp[i-1][j-people][prevProfit]
                        ) % MOD;
                    }
                }
            }
        }
        return dp[m][n][minProfit];
    }
}
