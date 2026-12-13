class Solution {
    public int f(int i,int j,int m,int n){
        if(i==0 && j==0) return 1;
        if(i<0 || j<0 || i>=m || j>=n) return 0;

        int up=f(i-1,j,m,n);
        int left=f(i,j-1,m,n);
        return up+left;
    }
    public int uniquePaths(int m, int n) {
        int dp[][]=new int[m][n];
        dp[0][0]=1;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(i==0&&j==0) continue;
                int up=0,left=0;
                if(i-1>=0) up=dp[i-1][j];
                if(j-1>=0) left=dp[i][j-1];
                dp[i][j]=up+left;
            }
        }
        return dp[m-1][n-1];
    }
}