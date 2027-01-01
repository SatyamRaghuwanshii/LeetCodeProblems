/*
Problem: Distance Of Nearest Cell Having 1 1587115620
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/distance-of-nearest-cell-having-1-1587115620/1
*/

for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] == 0){
                    grid[i][j] = 1;
                }else{
                    grid[i][j] = 0;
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
                    grid[r][c] = grid[row][col] + 1;
                    q.add(new Pair(r,c));
                    vis[r][c] = true;
                }
            }
        }
        ArrayList<ArrayList<Integer>> res = new ArrayList<>();
        for(int[] row : grid){
            ArrayList<Integer> li = new ArrayList<>();
            for(int elem : row){
                li.add(elem);
            }
            res.add(li);
        }
        return res;
    }
}