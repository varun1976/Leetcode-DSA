class Solution {
    public int numIslands(char[][] grid) {
        int m=grid.length,n=grid[0].length;
        boolean vis[][]=new boolean[m][n];

        int islands=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]=='1' && !vis[i][j]){
                    islands++;
                    dfs(i,j,grid,m,n,vis);
                }
            }
        }
        return islands;
    }

    public void dfs(int row,int col,char grid[][],int m,int n,boolean vis[][]){
        if(row<0 || row>=m || col<0 || col>=n || vis[row][col] || grid[row][col]!='1') return;
        vis[row][col]=true;
        dfs(row-1,col,grid,m,n,vis);
        dfs(row,col+1,grid,m,n,vis);
        dfs(row+1,col,grid,m,n,vis);
        dfs(row,col-1,grid,m,n,vis);
    }
}