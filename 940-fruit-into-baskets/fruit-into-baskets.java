class Solution {
    public int totalFruit(int[] fruits) {
        int n=fruits.length;
        int l=0,r=0;
        int maxi=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        while(r<n){
            int type=fruits[r];
            map.put(type,map.getOrDefault(type,0)+1);
            while(map.size()>2){
                map.put(fruits[l],map.get(fruits[l])-1);
                if(map.get(fruits[l])==0) map.remove(fruits[l]);
                l++;
            }
            maxi=Math.max(maxi,r-l+1);
            r++;
        }
        return maxi;
    }
}