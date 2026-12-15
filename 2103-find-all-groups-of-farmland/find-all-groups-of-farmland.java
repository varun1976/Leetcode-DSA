class Solution {
    public int maxRow=0,maxCol=0;
    public int[][] findFarmland(int[][] land) {
        int m=land.length,n=land[0].length;
        boolean vis[][]=new boolean[m][n];
        ArrayList<int[]> res=new ArrayList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(!vis[i][j] && land[i][j]==1){
                    maxRow=i;maxCol=j;
                    dfs(i,j,vis,land);
                    res.add(new int[]{i,j,maxRow,maxCol});
                }
            }
        }
        return res.toArray(new int[0][]); 
    }
    public void dfs(int row,int col,boolean vis[][],int land[][]){
        int m=land.length,n=land[0].length;
        if(row<0 || row>=m || col<0 || col>=n || vis[row][col] || land[row][col]!=1) return;
        vis[row][col]=true;
        maxRow=Math.max(maxRow,row);
        maxCol=Math.max(maxCol,col);
        dfs(row-1,col,vis,land);
        dfs(row,col+1,vis,land);
        dfs(row+1,col,vis,land);
        dfs(row,col-1,vis,land);
    }
}