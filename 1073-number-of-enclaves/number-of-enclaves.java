class Solution {
    public int numEnclaves(int[][] grid) {
        int m=grid.length,n=grid[0].length;
        int count=0;
        for(int i=0;i<n;i++){
            if(grid[0][i]==1) dfs(0,i,grid,m,n);
            if(grid[m-1][i]==1) dfs(m-1,i,grid,m,n);
        }
        
        for(int i=0;i<m;i++){
            if(grid[i][0]==1) dfs(i,0,grid,m,n);
            if(grid[i][n-1]==1) dfs(i,n-1,grid,m,n);
        }
        
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1) count++;
            }
        }
        return count;
    }

    public void dfs(int row,int col,int grid[][],int m,int n){
        if(row<0 || row>=m || col<0 || col>=n || grid[row][col]==0) return;
        grid[row][col]=0;
        dfs(row-1,col,grid,m,n);
        dfs(row,col+1,grid,m,n);
        dfs(row+1,col,grid,m,n);
        dfs(row,col-1,grid,m,n);
    }
}