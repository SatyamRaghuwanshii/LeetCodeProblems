class Solution {
    public int findCircleNum(int[][] isConnected) {
        ArrayList<ArrayList<Integer>> adjli = new ArrayList<ArrayList<Integer>>();
        int V = isConnected.length;
        for(int i = 0; i<V; i++){
            adjli.add(new ArrayList<Integer>());
        }
        for(int i = 0; i<V; i++){
            for(int j = 0; j<V; j++){
                if(isConnected[i][j] == 1 && i!=j){
                    adjli.get(i).add(j);
                    adjli.get(j).add(i);
                }
            }
        }
        boolean[] vis = new boolean[V];
        int count = 0;
        for(int i = 0; i<V; i++){
            if(!vis[i]){
                count++;
                dfs(vis,adjli,i);
            }
        }
        return count;
    }
    private void dfs(boolean[] vis, ArrayList<ArrayList<Integer>> adjli, int node){
        vis[node] = true;
        for(int i: adjli.get(node)){
            if(!vis[i]){
                dfs(vis,adjli,i);
            }
        }
    }
}