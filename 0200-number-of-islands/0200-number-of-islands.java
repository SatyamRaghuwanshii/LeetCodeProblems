class Solution {
    int[] rows = {-1,0,1,0};
    int[] cols = {0,-1,0,1};
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int count = 0;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] != '0'){
                    count++;
                    dfs(n, m, grid, i, j);
                }
            }
        }
        return count;
    }
    private void dfs(int n, int m, char[][] grid, int row, int col){
        for(int i = 0; i<4; i++){
            grid[row][col] = '0';
            int cr = rows[i] + row;
            int cl = cols[i] + col;
            if(cr > -1 && cr < n && cl > -1 && cl < m && grid[cr][cl] != '0'){
                dfs(n, m, grid, cr, cl);
            }
        }
    }
}