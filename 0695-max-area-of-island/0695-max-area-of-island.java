class Solution {
    int max;
    public int maxAreaOfIsland(int[][] grid) {
        max = 0;
        int N = grid.length;
        int M = grid[0].length;
        boolean[][] vis = new boolean[N][M];
        int[] rows = {-1, 0, 1, 0};
        int[] cols = {0, -1, 0, 1};
        for(int i = 0; i < N; i++){
            for(int j = 0; j < M; j++){
                if(grid[i][j] == 1 && !vis[i][j]){
                    int count = dfs(N, M, grid, vis, i, j, rows, cols);
                    max = Math.max(count,max);
                }
            }
        }
        return max;
    }
    private int dfs(int N, int M, int[][] grid, boolean[][]vis, int row, int col, int[]rows, int[]cols){
        vis[row][col] = true;
        int count = 1;
        for(int i = 0; i < 4; i++){
            int currRow = rows[i] + row;
            int currCol = cols[i] + col;
            if((((currRow > -1 && currRow < N) && (currCol>-1 && currCol < M)) &&
            (grid[currRow][currCol] != 0)) &&
            !vis[currRow][currCol]){
                count += dfs(N, M, grid, vis, currRow, currCol, rows, cols);
            }
        }
        return count;
    }
}