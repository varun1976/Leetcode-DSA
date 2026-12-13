class Solution {
    public int f(int ind,int nums[],Integer dp[]){
        if(ind==0) return nums[0];
        if(ind<0) return 0;
        if(dp[ind]!=null) return dp[ind];
        int take=nums[ind]+f(ind-2,nums,dp);
        int notTake=f(ind-1,nums,dp);
        return dp[ind]=Math.max(take,notTake);
    }
    public int rob(int[] nums) {
        int n=nums.length;
        Integer dp[]=new Integer[n+1];
        dp[1]=nums[0];
        dp[0]=0;
        for(int ind=1;ind<n;ind++){
            int take=nums[ind]+dp[ind-2+1];
            int notTake=dp[ind];
            dp[ind+1]=Math.max(take,notTake);
        }
        return dp[n];
    }
}