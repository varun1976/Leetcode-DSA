class Cell{
    int row,col,dist;
    Cell(int row,int col,int dist){
        this.row=row;
        this.col=col;
        this.dist=dist;
    }
}

class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n=grid.length;
        if(grid[0][0]==1) return -1;
        if(n==1) return 1;
        int minDist=0;
        int dr[]={-1,-1,0,1,1,1,0,-1};
        int dc[]={0,1,1,1,0,-1,-1,-1};
        Queue<Cell> q=new LinkedList<>();
        q.add(new Cell(0,0,1));
        while(!q.isEmpty()){
            Cell currCell=q.poll();
            int currRow=currCell.row;
            int currCol=currCell.col;
            int currDist=currCell.dist;
            if(currRow==n-1 && currCol==n-1) return currDist;
            for(int i=0;i<8;i++){
                int adjRow=currRow+dr[i];
                int adjCol=currCol+dc[i];
                if(adjRow>=0 && adjRow<n && adjCol>=0 && adjCol<n && grid[adjRow][adjCol]==0){
                    q.add(new Cell(adjRow,adjCol,currDist+1));
                    grid[adjRow][adjCol]=1;
                    
                }
            }
            
        }
        return -1;
    }
}