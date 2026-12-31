class Solution {
    int[] rows = {-1,0,1,0};
    int[] cols = {0,-1,0,1};
    public int nearestExit(char[][] maze, int[] entrance) {
        int n = maze.length;
        int m = maze[0].length;
        Deque<int[]> q = new ArrayDeque<>();
        int i = entrance[0];
        int j = entrance[1];
        q.add(new int[]{i,j,0});
        maze[i][j] = '+';
        int minDis = Integer.MAX_VALUE;
        while(!q.isEmpty()){
            int[] cell = q.poll();
            int dis = cell[2];
            for(int k = 0; k < 4; k++){
                int r = cell[0] + rows[k];
                int c = cell[1] + cols[k];
                if((r<0 || c<0 || r>=n || c>=m) && (cell[0] != i || cell[1] != j)){
                    minDis = Math.min(minDis,dis);
                }else if(r>-1 && c>-1 && r<n && c<m && maze[r][c] != '+'){
                    q.add(new int[]{r,c,dis+1});
                    maze[r][c] = '+';
                }
            }
        }
        return minDis == Integer.MAX_VALUE? -1:minDis;
    }
}