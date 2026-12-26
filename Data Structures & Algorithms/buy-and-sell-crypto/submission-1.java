class Solution {

    public static int solve(int i,int j,int[] prices,int[][] dp){
        if(j==2)return 0;
        if(i>=prices.length)return 0;
        if(dp[i][j]!=-1)return dp[i][j];
        int op1=0,op2=0;
        if(j==0){
            int leave=solve(i+1,j,prices,dp) ;
            int buy=-prices[i]+solve(i+1,1,prices,dp);
             op1=Math.max(leave,buy);
        }else{
            int leave=solve(i+1,j,prices,dp);
            int sell=+prices[i] + solve(i+1,2,prices,dp);
             op2=Math.max(leave,sell);
        }

        return dp[i][j]=Math.max(op1,op2);
    }
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int[][] dp=new int[n+1][2];
        // for(int i=0;i<n;i++)Arrays.fill(dp[i],-1);
    
        // return solve(0,0,prices,dp);
        for (int i = n - 1; i >= 0; i--) {
            for (int isbuy = 0; isbuy <= 1; isbuy++) {
                if (isbuy == 0) {
                    int leave = dp[i + 1][0];
                    int buy = -prices[i] + dp[i + 1][1];
                    dp[i][0] = Math.max(leave, buy);
                } else {
                    int leave = dp[i + 1][1];
                    int sell = prices[i]; // since only 1 transaction is allowed
                    dp[i][1] = Math.max(leave, sell);
                }
            }
        }

        return dp[0][0];
        

    }
}
