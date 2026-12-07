class Solution {
     class Pair{
        int row;
        int col;
        public Pair(int row, int col){
            this.row = row;
            this.col = col;
        }
    }
    public int numIslands(char[][] grid) {
        boolean[][] vis= new boolean[grid.length][grid[0].length];
        int count=0;

        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]=='1' && !vis[i][j]){
                    bfs(grid,vis,i,j);
                    count++
                    ;
                   
                }
            }
        }
         return count;
    }
        public void bfs(char[][]grid, boolean[][]vis, int i,int j){
              int m = grid.length;
        int n = grid[0].length;
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(i,j));
        vis[i][j] = true;
        while(!q.isEmpty()){
            Pair front = q.poll();
            int row = front.row;
            int col = front.col;

            //Right
            if((col+1)<n){
                if(grid[row][col+1] == '1' && vis[row][col+1] != true){
                    q.add(new Pair(row,col+1));
                    vis[row][col+1] = true;
                }
            };

            //Left
            if((col-1)>=0){
                if(grid[row][col-1] == '1' && vis[row][col-1] != true ){
                    q.add(new Pair(row, col-1));
                    vis[row][col-1] = true;
                }
            }

            //Up
            if((row-1>=0)){
                if(grid[row-1][col] == '1' && vis[row-1][col] != true  ){
                    q.add(new Pair(row-1,col));
                    vis[row-1][col] = true;
                }
            }

            if((row+1)<m){
                if(grid[row+1][col]=='1' && vis[row+1][col] != true ){
                    q.add(new Pair(row+1,col));
                    vis[row+1][col] = true;
                }
            }

        }

    }
}