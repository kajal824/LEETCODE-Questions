class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        DSU ds = new DSU(edges.length+1);
        
        for(int arr []: edges){
            int u = arr[0];
            int v = arr[1];

            if(ds.find(u)==ds.find(v)){
                return arr;
            }else{
                ds.union(u,v);
            }
        }

        return new int[0];

        
    }
}
class DSU {
    int[] parent;
    int[] rank;

    public DSU(int n) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
    }

    public int find(int x) {
        if (parent[x] == x) {
            return x;
        }
        return parent[x] = find(parent[x]);
    }

    public void union(int x, int y) {
        int px = find(x);
        int py = find(y);

        if (px == py) {
            return;
        }

        if (rank[px] < rank[py]) {
            parent[px] = py;
        } else if (rank[px] > rank[py]) {
            parent[py] = px;
        } else {
            parent[py] = px;
            rank[px]++;
        }
    }
}
