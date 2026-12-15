class Solution {
    public int maxRow=0,maxCol=0;
    public int[][] findFarmland(int[][] land) {
        int m=land.length,n=land[0].length;
        ArrayList<int[]> res=new ArrayList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(land[i][j]==1){
                    maxRow=i;maxCol=j;
                    dfs(i,j,land);
                    res.add(new int[]{i,j,maxRow,maxCol});
                }
            }
        }
        return res.toArray(new int[0][]); 
    }
    public void dfs(int row,int col,int land[][]){
        int m=land.length,n=land[0].length;
        if(row<0 || row>=m || col<0 || col>=n || land[row][col]!=1) return;
        land[row][col]=0;
        maxRow=Math.max(maxRow,row);
        maxCol=Math.max(maxCol,col);
        dfs(row-1,col,land);
        dfs(row,col+1,land);
        dfs(row+1,col,land);
        dfs(row,col-1,land);
    }
}