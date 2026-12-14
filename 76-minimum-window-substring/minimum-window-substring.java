class Solution {
    public String minWindow(String s, String t) {
        if(t.length() == 0 || s.length() < t.length()) return "";

        int[] freq = new int[128];
        //store freq of every char in t
        for(int i=0;i<t.length();i++){
            freq[t.charAt(i)]++;
        }
        int left=0,right=0,start=0;
        int missing=t.length();

        int minLen = Integer.MAX_VALUE;

        while(right<s.length()){
            char ch = s.charAt(right); 
            if(freq[ch]>0){
                missing--;
            }
            freq[ch]--;
            while(missing == 0){
                int len = right-left+1;
                if(len < minLen){
                    minLen = len;
                    start = left;
                }

                char c = s.charAt(left); 
                freq[c]++;
                if(freq[c]>0){
                    missing++;
                }
                left++;
            }
            right++;
        }
        if(minLen == Integer.MAX_VALUE) return "";
        return s.substring(start,start+minLen);
    }
}