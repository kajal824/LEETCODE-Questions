class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
       List<List<Integer>> l = new ArrayList<>(); 

        for(int i=0; i<n; i++){
            l.add(new ArrayList<>());
        }

        for(int[] a: edges){
            int u = a[0];
            int v = a[1];
            l.get(u).add(v);
            l.get(v).add(u);
        }

        return solve(source, destination, l);
        
    }

    public boolean solve(int s, int d, List<List<Integer>> l){
        HashSet<Integer> vis = new HashSet<>();
        Queue<Integer> q = new LinkedList<>();

        q.add(s);
        //vis.add(s); 
        while(!q.isEmpty()){
            int tr = q.poll();

            if(vis.contains(tr)){
                continue;
            }
            vis.add(tr);

            if(tr==d){
                return true;
            }
            for(int k : l.get(tr)){
                if(!vis.contains(k)){
                    q.add(k);
                    //vis.add(k); 

                }
            }
        }
        return false;

    }
}