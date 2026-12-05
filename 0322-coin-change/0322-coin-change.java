class Solution {
    public int coinChange(int[] coins, int amount) {
        int[][] dp=new int[coins.length+1][amount+1];
        for(int i=0;i<dp.length;i++){
            dp[i][0]=0;
        }
        for(int j=1;j<=amount;j++){
            dp[0][j]=amount+1;
        }
        for(int i=1;i<dp.length;i++){
            for(int j=1;j<=amount;j++){
                dp[i][j]=dp[i-1][j];
                if(j>=coins[i-1])
                dp[i][j]=Math.min(dp[i][j],dp[i][j-coins[i-1]]+1);
            }
        }
        return dp[coins.length][amount]>amount?-1:dp[coins.length][amount];
    }
}