class Solution {
    public int minimumEffortPath(int[][] heights) {
        int n = heights.length;
        int m = heights[0].length;

        int[][] dist = new int[n][m];

        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        // {effort, row, column}
        pq.offer(new int[]{0, 0, 0});
        dist[0][0] = 0;

        int[][] dirs = {{1,0}, {0,1}, {-1,0}, {0,-1}};

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();

            int max = curr[0];
            int sr = curr[1];
            int sc = curr[2];

            if (sr == n - 1 && sc == m - 1) {
                return max;
            }

            if (max > dist[sr][sc]) continue;

            for (int[] dir : dirs) {
                int r = sr + dir[0];
                int c = sc + dir[1];

                if (r >= 0 && r < n && c >= 0 && c < m) {

                    int diff = Math.abs(
                        heights[sr][sc] - heights[r][c]
                    );

                    int effort = Math.max(max, diff);

                    if (effort < dist[r][c]) {
                        dist[r][c] = effort;
                        pq.offer(new int[]{effort, r, c});
                    }
                }
            }
        }

        return 0;
    }
}