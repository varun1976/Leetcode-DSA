class Solution {
    public int longestOnes(int[] nums, int k) {
        int n=nums.length;
        int l=0,r=0;
        int maxi=0,zcount=0;
        while(r<n){
            if(nums[r]==0){
                zcount++;
            }
            if(zcount>k){
                if(nums[l]==0) k++;
                l++;
            }else{
                maxi=Math.max(maxi,r-l+1);
            }
            r++;
        }
        return maxi;
    }
}