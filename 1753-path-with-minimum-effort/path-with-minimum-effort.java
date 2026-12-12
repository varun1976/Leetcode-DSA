class Cell{
    int row,col,effort;
    Cell(int row,int col,int effort){
        this.row=row;
        this.col=col;
        this.effort=effort;
    }
}
class Solution {
    public int minimumEffortPath(int[][] heights) {
        int m=heights.length,n=heights[0].length;
        PriorityQueue<Cell> pq=new PriorityQueue<>((a,b)->Integer.compare(a.effort,b.effort));
        boolean vis[][]=new boolean[m][n];
        int dr[]={-1,0,1,0};
        int dc[]={0,1,0,-1};
        pq.add(new Cell(0,0,0));
        while(!pq.isEmpty()){
            Cell currCell=pq.poll();
            int currRow=currCell.row;
            int currCol=currCell.col;
            int currEffort=currCell.effort;
            if(vis[currRow][currCol]) continue;
            vis[currRow][currCol]=true;
            if(currRow==m-1 && currCol==n-1) return currEffort;
            for(int i=0;i<4;i++){
                int adjRow=currRow+dr[i];
                int adjCol=currCol+dc[i];
                if(adjRow>=0 && adjRow<m && adjCol>=0 && adjCol<n && !vis[adjRow][adjCol]){
                    int diff=Math.abs(heights[currRow][currCol]-heights[adjRow][adjCol]);
                    int newEffort=Math.max(currEffort,diff);
                    pq.add(new Cell(adjRow,adjCol,newEffort));
                }
            }
        }
        return 0;
    }
}