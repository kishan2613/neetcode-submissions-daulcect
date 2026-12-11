class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int n = obstacleGrid.length;
        int m = obstacleGrid[0].length;

        int[][] dp = new int[n][m];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return dfs(obstacleGrid, 0, 0, dp);
    }

    public int dfs(int[][] grid, int sr, int sc, int[][] dp) {
        int n = grid.length;
        int m = grid[0].length;

        // Out of bounds or obstacle
        if (sr >= n || sc >= m || grid[sr][sc] == 1) {
            return 0;
        }

        // Reached destination
        if (sr == n - 1 && sc == m - 1) {
            return 1;
        }

        // Already calculated
        if (dp[sr][sc] != -1) {
            return dp[sr][sc];
        }

        int down = dfs(grid, sr + 1, sc, dp);
        int right = dfs(grid, sr, sc + 1, dp);

        return dp[sr][sc] = down + right;
    }
}