class Solution {
    public int countPaths(int n, int[][] roads) {
         List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        final int MOD = 1_000_000_007;
        long[] dist=new long[adj.size()];
        long[] ways=new long[adj.size()];
          for (int[] road : roads) {
            int u = road[0], v = road[1], time = road[2];
            adj.get(u).add(new int[]{v, time});
            adj.get(v).add(new int[]{u, time});
        }
        Arrays.fill(dist,Long.MAX_VALUE);
        Arrays.fill(ways,Long.MAX_VALUE);
        dist[0]=0;
        ways[0]=1;
           PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        pq.offer(new long[]{0, 0});
          while (!pq.isEmpty()) {
            long[] curr = pq.poll();
            long d = curr[0];
            int u = (int) curr[1];
           if (d > dist[u]) continue;

            for (int[] edge : adj.get(u)) {
                int v = edge[0];
                long time = edge[1];

                if (dist[u] + time < dist[v]) {
                dist[v] = dist[u] + time;
                    ways[v] = ways[u];
                    pq.offer(new long[]{dist[v], v});
                } else if (dist[u] + time == dist[v]) {
            
                    ways[v] = (ways[v] + ways[u]) % MOD;
                }
            }
        }

        return (int) (ways[n - 1] % MOD);
    }
}