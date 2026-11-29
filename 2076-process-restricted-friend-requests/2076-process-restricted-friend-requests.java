class Solution {
    static class DSU {
        int[] parent;
        int[] rank;

        DSU(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        void union(int a, int b) {
            int ra = find(a);
            int rb = find(b);
            if (ra == rb) {
                return;
            }
            if (rank[ra] < rank[rb]) {
                parent[ra] = rb;
            } else if (rank[ra] > rank[rb]) {
                parent[rb] = ra;
            } else {
                parent[rb] = ra;
                rank[ra]++;
            }
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        DSU dsu = new DSU(n);
        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int rootU = dsu.find(requests[i][0]);
            int rootV = dsu.find(requests[i][1]);

            if (rootU == rootV) {
                ans[i] = true;
                continue;
            }

            boolean allowed = true;
            for (int[] res : restrictions) {
                int rootX = dsu.find(res[0]);
                int rootY = dsu.find(res[1]);

                if ((rootX == rootU && rootY == rootV) || (rootX == rootV && rootY == rootU)) {
                    allowed = false;
                    break;
                }
            }

            ans[i] = allowed;
            if (allowed) {
                dsu.union(rootU, rootV);
            }
        }

        return ans;
    }
}