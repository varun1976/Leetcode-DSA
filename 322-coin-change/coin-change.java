class Solution {
    public int f(int ind,int target,int coins[]){
        if(target==0) return 0;
        if(ind==0){
            if(target%coins[0]==0) return target/coins[0];
            return (int)1e7;
        }

        int take=(int)1e7;
        if(target-coins[ind]>=0) take=1+f(ind,target-coins[ind],coins);
        int notTake=f(ind-1,target,coins);

        return Math.min(take,notTake);
    }
    public int coinChange(int[] coins, int amount) {
        int n=coins.length;
        int dp[][]=new int[n][amount+1];
        for(int i=0;i<n;i++) dp[i][0]=0;
        for(int i=1;i<=amount;i++){
            if(i%coins[0]==0) dp[0][i]=i/coins[0];
            else dp[0][i]=(int)1e7;
        }
        for(int ind=1;ind<n;ind++){
            for(int target=1;target<=amount;target++){
                int take=(int)1e7;
                if(target-coins[ind]>=0) take=1+dp[ind][target-coins[ind]];
                int notTake=dp[ind-1][target];

                dp[ind][target]=Math.min(take,notTake);

            }
        }
        return dp[n-1][amount]==1e7?-1:dp[n-1][amount];
    }
}