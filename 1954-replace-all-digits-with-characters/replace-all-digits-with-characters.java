class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        int n=s.length();
        for(int i=0;i<n;i++){
            if(i%2==0) sb.append(s.charAt(i));
            else{
                int charAscii=(int)s.charAt(i-1);
                int digitAscii=(int)s.charAt(i)-'0';
                sb.append((char)(charAscii+digitAscii));
            }
        }
        return sb.toString();
    }
}