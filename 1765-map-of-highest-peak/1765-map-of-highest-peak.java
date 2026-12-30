class Pair{
    int row;
    int col;
    Pair(int row, int col){
        this.row = row;
        this.col = col;
    }
}
class Solution {
    public int[][] highestPeak(int[][] isWater) {
        int n = isWater.length;
        int m = isWater[0].length;
        Deque<Pair> q = new ArrayDeque<>();
        boolean[][] vis = new boolean[n][m];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(isWater[i][j] == 0){
                    isWater[i][j] = 1;
                }else{
                    isWater[i][j] = 0;
                    vis[i][j] = true;
                    q.add(new Pair(i,j));
                }
            }
        }
        int[] rows = {-1,0,1,0};
        int[] cols = {0,-1,0,1};
        while(!q.isEmpty()){
            int row = q.peek().row;
            int col = q.peek().col;
            q.poll();
            for(int i = 0; i < 4; i++){
                int r = row + rows[i];
                int c = col + cols[i];
                if(r>-1 && c>-1 && r<n && c<m && !vis[r][c]){
                    isWater[r][c] = isWater[row][col] + 1;
                    q.add(new Pair(r,c));
                    vis[r][c] = true;
                }
            }
        }
        return isWater;
    }
}