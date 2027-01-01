class Solution {
    public int findCircleNum(int[][] isConnected) {

        int cnt = 0;
        int n = isConnected.length;

        boolean[] vis = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (!vis[i]) {

                cnt++;

                dfs(isConnected, i, vis);

            }
        }

        return cnt;
    }

    public void dfs(int[][] isConnected, int u, boolean[] vis) {
        vis[u] = true;
        for (int v = 0; v < isConnected.length; v++) {
            if (isConnected[u][v] == 1 && !vis[v]) {
                dfs(isConnected, v, vis);
            }
        }
    }
}
