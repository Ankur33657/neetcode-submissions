class Solution {

    public static int solve(int i,int prev,int[] nums,int[][] dp){
        if(i>=nums.length)return 0;
        if(dp[i][prev+1]!=-1)return dp[i][prev+1];
        int take=0,nottake=0;
          nottake=solve(i+1,prev,nums,dp);
        if(prev==-1 || nums[i]==nums[prev] +1){
          take=1+solve(i+1,i,nums,dp);
        }
        return dp[i][prev+1]=Math.max(take,nottake);

    }
    public int longestConsecutive(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        // int[][] dp=new int[n+1][n+1];
        // for(int i=0;i<n;i++){
        //     Arrays.fill(dp[i],-1);
        // }
      
        // return solve(0,-1,nums,dp);
        // for(int i=n-1;i>=0;i--){
        //     for(int prev=i-1;prev>=-1;prev--){
        //         int nottake=dp[i+1][prev+1];
        //         int take=0;
        //          if(prev==-1 || nums[i]==nums[prev] +1){
        //            take=1+dp[i+1][i+1];
        //          }
        //          dp[i][prev+1]=Math.max(take,nottake);
        //     }
        // }
        // return dp[0][0];
        if(n==0)return 0;
        int mxLen=1;
        int curr=1;
        for(int i=1;i<n;i++){
          if(nums[i]==nums[i-1])continue;
          else if(nums[i]==nums[i-1] +1){
            curr++;
          }else{
            mxLen=Math.max(mxLen,curr);
            curr=1;
          }

        }
        return Math.max(mxLen,curr);
        
    }
}
