class Solution {
    public int findCenter(int[][] edges) {
        ArrayList<ArrayList<Integer>> adjLi = new ArrayList<>();
        int n = edges.length;
        for(int i = 0; i<=n+1; i++){
            adjLi.add(new ArrayList<>());
        }
        int node = 0;
        for(int[] edge:edges){
            int u = edge[0];
            int v = edge[1];
            adjLi.get(u).add(v);
            adjLi.get(v).add(u);
            node = adjLi.get(u).size() > adjLi.get(v).size()? u : v;
        }
        return node;
    }
}