/*
Problem: Depth First Traversal For A Graph
Difficulty: Easy
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/depth-first-traversal-for-a-graph/1
*/

class Solution {
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        ArrayList<Integer> li = new ArrayList<>();
        boolean[] vis = new boolean[V];
        dfs(0,li,vis, adj);
        return li;
    }
    private void dfs(int node, ArrayList<Integer> li, boolean[] vis, ArrayList<ArrayList<Integer>> adj){
        vis[node] = true;
        li.add(node);
        for(int i: adj.get(node)){
            if(!vis[i]){
                dfs(i,li,vis,adj);
            }
        }
    }
}