class Solution {
    public int f(int ind,int prev,int nums[],int n){
        if(ind==n) return 0;
        int take=0;
        if(prev==-1 || nums[prev]<nums[ind]){
            take=1+f(ind+1,ind,nums,n);
        }
        int notTake=f(ind+1,prev,nums,n);
        return Math.max(take,notTake);
    }
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        int next[]=new int[n+1];
        int curr[]=new int[n+1];
        for(int ind=n-1;ind>=0;ind--){
            for(int prev=ind-1;prev>=-1;prev--){
                int take=0;
                if(prev==-1 || nums[prev]<nums[ind]){
                    take=1+next[ind+1];
                }
                int notTake=next[prev+1];
                curr[prev+1]=Math.max(take,notTake);
     
            }
            next=curr;
        }
        return curr[0];
    }
}