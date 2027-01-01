/*
Problem: Shortest Path In A Binary Maze 1655453161
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/shortest-path-in-a-binary-maze-1655453161/1
*/

class Solution {
    public int shortestPath(int[][] grid, int[] src, int[] dest) {
        int n = grid.length;
        int m = grid[0].length;
        if(src == dest) return 0;
        Deque<int[]> q = new ArrayDeque<>();
        if(grid[src[0]][src[1]] == 1){
            q.add(new int[]{src[0],src[1],0});
            grid[src[0]][src[1]] = 0;
        }
        int[] rows = {-1,0,1,0};
        int[] cols = {0,-1,0,1};
        while(!q.isEmpty()){
            int[] cell = q.poll();
            int row = cell[0];
            int col = cell[1];
            int dis = cell[2];
            if(row == dest[0] && col == dest[1]){
                return dis;
            }
            for(int i = 0; i < 4; i++){
                int r = rows[i] + row;
                int c = cols[i] + col;
                if(r>-1 && c>-1 && r<n && c<m && grid[r][c] != 0){
                    q.add(new int[]{r,c,dis+1});
                    grid[r][c] = 0;
                }
            }
        }
        return -1;
    }
}