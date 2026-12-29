class Pair{
    int row;
    int col;
    int time;
    Pair(int row, int col, int time){
        this.row = row;
        this.col = col;
        this.time = time;
    }
}
class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        Deque<Pair> q = new LinkedList<>();
        int fresh = 0;
        int tm = 0;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] == 2){
                    q.add(new Pair(i,j,0));
                }
                if(grid[i][j] == 1){
                    fresh++;
                }
            }
        }
        int[] rows = {-1,0,1,0};
        int[] cols = {0,-1,0,1};
        int count = 0;
        while(!q.isEmpty()){
            Pair org = q.poll();
            int r = org.row;
            int c = org.col;
            int t = org.time;
            tm = Math.max(t,tm);
            for(int i = 0; i < 4; i++){
                int row = rows[i] + r;
                int col = cols[i] + c;
                if(row>-1 && row<n && col>-1 && col<m && grid[row][col] == 1){
                    count++;
                    q.add(new Pair(row,col, t+1));
                    grid[row][col] = 2;
                }
            }
        }
        return count != fresh? -1:tm;
    }
}