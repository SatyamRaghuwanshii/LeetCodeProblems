/*
Problem: Flood Fill Algorithm1856
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/flood-fill-algorithm1856/1
*/

class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int iniColor = image[sr][sc];
        int[][] newImg = image;
        int[] delRow = {-1,0,1,0};
        int[] delCol = {0,1,0,-1};
        dfs(sr,sc,iniColor,delRow,delCol,newImg,image,color);
        return newImg;
    }
    private void dfs(int row, int col, int iniColor, int[] delRow, int[] delCol, int[][] newImg, int[][] image, int color){
        newImg[row][col] = color;
        for(int i=0; i<4; i++){
            int nRow = row + delRow[i];
            int nCol = col + delCol[i];
            int n = image.length;
            int m = image[0].length;
            if(nRow >= 0 && nRow<n && nCol>=0 && nCol<m && 
            image[nRow][nCol] == iniColor && newImg[nRow][nCol] != color){
                dfs(nRow,nCol,iniColor,delRow,delCol,newImg,image,color);
            }
        }
    }
}