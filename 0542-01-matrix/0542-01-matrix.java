class Pair{
    int row;
    int col;
    Pair(int row, int col){
        this.row = row;
        this.col = col;
    }
}
class Solution {
    int[] rows = {-1,0,1,0};
    int[] cols =  {0,-1,0,1};
    public int[][] updateMatrix(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;
        Deque<Pair> q = new ArrayDeque<>();
        boolean[][] vis = new boolean[n][m];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(mat[i][j] == 0){
                    vis[i][j] = true;
                    q.add(new Pair(i,j));
                }
            }
        }
        bfs(mat, n, m, q, vis);
        return mat;
    }
    void bfs(int[][]mat, int n, int m, Deque<Pair> q, boolean[][] vis){
        while(!q.isEmpty()){
            Pair cor = q.poll();
            int row = cor.row;
            int col = cor.col;
            int minDis = Integer.MAX_VALUE;
            for(int k = 0; k<4; k++){
                int r = rows[k]+row;
                int c = cols[k]+col;
                if(r>-1 && r<n && c>-1 && c<m && !vis[r][c] && mat[r][c] != 0){
                    mat[r][c] = mat[row][col] + 1;
                    vis[r][c] = true;
                    q.add(new Pair(r,c));
                }
            }
        }
    }
}