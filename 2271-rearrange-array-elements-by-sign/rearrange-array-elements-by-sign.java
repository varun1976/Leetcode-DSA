class Solution {
    public int[] rearrangeArray(int[] nums) {
        int res[]=new int[nums.length];
        int posCount=0,negCount=0;
        for(int num:nums){
            if(num>0){
                res[posCount*2]=num;
                posCount++;
            }
            else{
                res[negCount*2+1]=num;
                negCount++;
            }
        }
        return res;
    }
}