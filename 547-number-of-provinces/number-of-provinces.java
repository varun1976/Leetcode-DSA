class Solution {
    public int findCircleNum(int[][] isConnected) {
        int provinces=0;
        int V=isConnected.length;
        boolean vis[]=new boolean[V];
        for(int i=0;i<V;i++){
            if(!vis[i]){
                provinces++;
                dfs(i,isConnected,vis);
            }
        }
        return provinces;
    }

    public void dfs(int ver,int[][] isConnected,boolean vis[]){
        if(vis[ver]) return;
        vis[ver]=true;

        for(int i=0;i<isConnected.length;i++){
            if(isConnected[ver][i]==1){
                dfs(i,isConnected,vis);
            }
        }
    }
}