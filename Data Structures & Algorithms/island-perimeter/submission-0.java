class Solution {
    int count =0;
    public int islandPerimeter(int[][] grid) {
        int  n = grid.length;
        int m = grid[0].length;
        count = 0;
        boolean vis[][] =  new boolean[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==1 && vis[i][j]==false){
                    dfs(grid,i,j,vis);
                }
            }
        }
    return count;
    }

    public void dfs(int grid[][], int sr, int sc, boolean vis[][]){
        if(sr < 0 || sc < 0 || sr >= grid.length
            || sc >= grid[0].length || grid[sr][sc] == 0) {
            count++;
            return;
        }
        if(vis[sr][sc]) {
            return;
        }
        vis[sr][sc] = true;

        dfs(grid,sr-1,sc,vis);
        dfs(grid,sr+1,sc,vis);
        dfs(grid,sr,sc-1,vis);
        dfs(grid,sr,sc+1,vis);
    }
}