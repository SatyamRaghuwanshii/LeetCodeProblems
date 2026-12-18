class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int V = rooms.size();
        boolean[] vis = new boolean[V];
        dfs(vis,0,rooms);
        for(boolean visited:vis){
            if(!visited){
                return false;
            }
        }
        return true;
    }
    private void dfs(boolean[] vis, int node, List<List<Integer>> rooms){
        vis[node] = true;
        for(int i:rooms.get(node)){
            if(!vis[i]){
                dfs(vis,i,rooms);
            }
        }
    }
}