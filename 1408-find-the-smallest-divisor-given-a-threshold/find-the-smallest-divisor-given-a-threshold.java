class Solution {

    public static boolean isPossible(int nums[], int threshold, int divisor){
        int sum=0;
        for(int x:nums)
            sum+=(x+divisor-1)/divisor;
        return sum<=threshold;
    }
    public int smallestDivisor(int[] nums, int threshold) {
        int low=1,high=1;
        for(int x:nums)
            high=Math.max(high,x);
        while(low<=high){
            int mid=(low+high)/2;
            if(isPossible(nums,threshold,mid)){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return low;
    }
}