/*
Problem: Bfs Traversal Of Graph
Difficulty: Easy
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/bfs-traversal-of-graph/1
*/

class Solution {
    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        ArrayList<Integer> res = new ArrayList<>();
        boolean[] vis = new boolean[V];
        Deque<Integer> q = new ArrayDeque<>();
        q.add(0);
        vis[0] = true;
        while(!q.isEmpty()){
            int node = q.poll();
            res.add(node);
            for(int i: adj.get(node)){
                if(!vis[i]){
                    vis[i] = true;
                    q.add(i);
                }
            }
        }
        return res;
    }
}