/*
Problem: Detect Cycle In An Undirected Graph
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/detect-cycle-in-an-undirected-graph/1
*/

class pair{
    int node;
    int parent;
    pair(int node, int parent){
        this.node = node;
        this.parent = parent;
    }
}
class Solution {
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        boolean[] vis = new boolean[n];
        
        for(int i = 0; i < n; i++){
            if(!vis[i] && checkCycle(i, adj, vis)) return true;
        }
        
        return false;
    }
    private boolean checkCycle(int src, ArrayList<ArrayList<Integer>> adj, boolean[] vis){
        Deque<pair> q = new LinkedList<>();
        q.add(new pair(src,-1));
        vis[src] = true;
        while(!q.isEmpty()){
            int node = q.peek().node;
            int parent = q.peek().parent;
            q.poll();
            for(int adjNode: adj.get(node)){
                if(!vis[adjNode]){
                    vis[adjNode] = true;
                    q.add(new pair(adjNode,node));
                }else if(adjNode != parent){
                    return true;
                }
            }
        }
        return false;
    }
}