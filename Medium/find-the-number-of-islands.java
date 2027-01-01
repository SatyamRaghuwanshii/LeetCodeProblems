/*
Problem: Find The Number Of Islands
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/find-the-number-of-islands/1
*/

class Solution {
    int[] rows = {-1,0,1,0,-1,1,-1,1};
    int[] cols = {0,-1,0,1,-1,-1,1,1};
    public int countIslands(ArrayList<String> grid) {
        int n = grid.size();
        int m = grid.get(0).length();
        char[][] arr = new char[n][m];
        for(int i = 0; i<n; i++){
            arr[i] = grid.get(i).toCharArray();
        }
        int count = 0;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(arr[i][j] != 'W'){
                    count++;
                    dfs(n, m, arr, i, j);
                }
            }
        }
        return count;
    }
    private void dfs(int n, int m, char[][] arr, int row, int col){
        arr[row][col] = 'W';
        for(int i = 0; i<8; i++){
            int cr = rows[i] + row;
            int cl = cols[i] + col;
            if(cr > -1 && cr < n && cl > -1 && cl < m && arr[cr][cl] != 'W'){
                dfs(n, m, arr, cr, cl);
            }
        }
    }
}