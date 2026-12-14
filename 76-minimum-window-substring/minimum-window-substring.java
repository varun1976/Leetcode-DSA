class Solution {
    public String minWindow(String s, String t) {
        int n=s.length();
        int l=0,r=0,count=0;
        int mini=Integer.MAX_VALUE;
        int start=-1;
        HashMap<Character,Integer> map=new HashMap<>();
        for(char ch:t.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        while(r<n){
            char ch=s.charAt(r);
            if(map.getOrDefault(ch,0)>0){
                count++;
            }
            map.put(ch,map.getOrDefault(ch,0)-1);
            while(count==t.length()){
                if(r-l+1<mini){
                    mini=r-l+1;
                    start=l;
                }
                char left=s.charAt(l);
                map.put(left,map.get(left)+1);
                if(map.get(left)>0){
                    count--;
                }
                l++;
            }
            r++;
        }
        return start==-1?"":s.substring(start,start+mini);
    }
}