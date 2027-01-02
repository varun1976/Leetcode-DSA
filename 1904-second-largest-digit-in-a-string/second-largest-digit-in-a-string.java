class Solution {
    public int secondHighest(String s) {
        int first=-1,second=-1;
        for(char ch:s.toCharArray()){
            if(!Character.isDigit(ch)) continue;
            int val=ch-'0';
            if(first==-1) first=val;
            else if(first<val){
                second=first;
                first=val;
            }
            else if(first>val && second<val){
                second=val;
            }
        }
        return second;
    }
}