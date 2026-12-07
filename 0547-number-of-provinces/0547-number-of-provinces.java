class Solution {
    public int findCircleNum(int[][] isConnected) {
        int count = 0;
        boolean[] vis = new boolean[isConnected.length];
        
        for(int i=0;i<isConnected.length;i++){
            if(!vis[i]){
                count++;
                bfs(i,vis,isConnected);
            }
        }
        return count;
    }
    
    public void bfs(int i, boolean[] vis,int[][] isConnected){
        Queue<Integer> q = new LinkedList<>();
        vis[i] = true;
        q.add(i);
        while(!q.isEmpty()){
            int front = q.poll();
            for(int j=0;j<isConnected[front].length;j++){
                if(isConnected[front][j]==1 && !vis[j]){
                    vis[j] = true;
                    q.add(j);
                }
            }
        }
        return;
    }

}