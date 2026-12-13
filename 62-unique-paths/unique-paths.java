class Solution {
    public int f(int i,int j,int m,int n){
        if(i==0 && j==0) return 1;
        if(i<0 || j<0 || i>=m || j>=n) return 0;

        int up=f(i-1,j,m,n);
        int left=f(i,j-1,m,n);
        return up+left;
    }
    public int uniquePaths(int m, int n) {
        int curr[];
        int prev[]=new int[n];
        prev[0]=1;
        for(int i=0;i<m;i++){
            curr=new int[n];
            curr[0]=1;
            for(int j=0;j<n;j++){
                if(i==0&&j==0) continue;
                int up=0,left=0;
                if(i-1>=0) up=prev[j];
                if(j-1>=0) left=curr[j-1];
                curr[j]=up+left;
            }
            prev=curr;
        }
        return prev[n-1];
    }
}