class Solution {
    public int majorityElement(int[] nums) {
        int cand=nums[0];
        int count=0;
        for(int x:nums){
            if(cand==x) count++;
            else if(count==0){
                cand=x;
                count=1;
            }
            else count--;
        }
        return cand;
    }
}