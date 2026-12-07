class Solution {
    public int findCircleNum(int[][] isConnected) {
        int v=isConnected.length;
        boolean[] vis=new boolean[v+1];
        int result=0;
        for(int i=1;i<=v;i++){
            if(!vis[i]){
                result++;
                dfs(i,vis,isConnected,v);
            }
        }
        return result;
    }
    private void dfs(int node ,boolean[] vis,int[][] isConnected,int size){
        vis[node]=true;
        for(int i=1;i<=size;i++){
            if(isConnected[node-1][i-1]==1 && !vis[i]){
                dfs(i,vis,isConnected,size);
            }
        }
    }
}