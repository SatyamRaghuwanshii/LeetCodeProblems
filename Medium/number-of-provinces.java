/*
Problem: Number Of Provinces
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/number-of-provinces/1
*/

class Solution {
    int countConnected(int V, ArrayList<ArrayList<Integer>> edges) {
        ArrayList<ArrayList<Integer>> adjli = new ArrayList<ArrayList<Integer>>();
        for(int i = 0; i<V; i++){
            adjli.add(new ArrayList<>());
        }
        for(int i = 0; i< edges.size(); i++){
            int u = edges.get(i).get(0);
            int v = edges.get(i).get(1);
            
            adjli.get(v).add(u);
            adjli.get(u).add(v);
        }
        boolean[] vis = new boolean[V];
        int n = 0;
        for(int i = 0; i<V; i++){
            if(!vis[i]){
                n++;
                dfs(i,vis,adjli);
            }
        }
        return n;
    }
    private void dfs(int node, boolean[] vis, ArrayList<ArrayList<Integer>> adjli){
        vis[node] = true;
        for(int i : adjli.get(node)){
            if(!vis[i]){
                dfs(i,vis,adjli);
            }
        }
    }
}