class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        Deque<int[]> q = new ArrayDeque<>();
        if(grid[0][0] == 0){
            q.add(new int[]{0,0,1});
            grid[0][0] = 1;
        }
        int[] rows = {-1,-1,1,1,-1,0,1,0};
        int[] cols = {-1,1,-1,1,0,-1,0,1};
        while(!q.isEmpty()){
            int[] cell = q.poll();
            int row = cell[0];
            int col = cell[1];
            int dis = cell[2];
            if(row == n-1 && col == n-1){
                return dis;
            }
            for(int i = 0; i < 8; i++){
                int r = rows[i] + row;
                int c = cols[i] + col;
                if(r>-1 && c>-1 && r<n && c<n && grid[r][c] != 1){
                    q.add(new int[]{r,c,dis+1});
                    grid[r][c] = 1;
                }
            }
        }
        return -1;
    }
}