class Solution {
    public class DisjointSet {
        ArrayList<Integer> parent = new ArrayList<>();
        ArrayList<Integer> rank = new ArrayList<>();

        public DisjointSet(int n){
            for (int i = 0; i <= n; i++) {
                parent.add(i);
                rank.add(0);
            }
        }

        public int findParent(int node){
            if(node == parent.get(node)){
                return node;
            }
            int ultimateParent = findParent(parent.get(node));
            parent.set(node,ultimateParent);
            return parent.get(node);
        }

        public void unionByRank(int u, int v){
            int ulp_u = findParent(u);
            int ulp_v = findParent(v);
            if(ulp_v == ulp_u) return;
            if(rank.get(ulp_v) < rank.get(ulp_u)){
                parent.set(ulp_v,ulp_u);
            }else if(rank.get(ulp_v) > rank.get(ulp_u)){
                parent.set(ulp_u,ulp_v);
            }else{
                parent.set(ulp_v,ulp_u);
                int ulp_rank = rank.get(ulp_u);
                rank.set(ulp_u, ulp_rank+1);
            }
        }
    }
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        DisjointSet ds = new DisjointSet(n);
        for(int[] i: edges){
            ds.unionByRank(i[0],i[1]);
        }
        return ds.findParent(source) == ds.findParent(destination);
    }
}