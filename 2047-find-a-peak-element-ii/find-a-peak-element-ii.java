class Solution {
    public int[] findPeakGrid(int[][] mat) {
        int m=mat.length,n=mat[0].length;
        int row=0,col=0;
        int dr[]={-1,0,1,0},dc[]={0,1,0,-1};
        while(row<m && col<n){
            int adjMax=mat[row][col];
            int nextRow=-1,nextCol=-1;
            for(int i=0;i<4;i++){
                int adjRow=row+dr[i];
                int adjCol=col+dc[i];
                if(adjRow<0 ||adjRow>=m||adjCol<0||adjCol>=n) continue;
                if(adjMax<mat[adjRow][adjCol]){
                    nextRow=adjRow;nextCol=adjCol;
                    adjMax=mat[adjRow][adjCol];
                }
            }
            if(nextRow==-1 && nextCol==-1) return new int[]{row,col};
            row=nextRow;col=nextCol;
        }
        return new int[]{-1,-1};
    }
}