class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int nextGroupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = nextGroupId++;
            }
        }
        int totalGroups = nextGroupId;

        List<List<Integer>> groupAdj = new ArrayList<>(totalGroups);
        int[] groupInDeg = new int[totalGroups];
        for (int g = 0; g < totalGroups; g++) {
            groupAdj.add(new ArrayList<>());
        }

        List<List<Integer>> itemAdj = new ArrayList<>(n);
        int[] itemInDeg = new int[n];
        for (int i = 0; i < n; i++) {
            itemAdj.add(new ArrayList<>());
        }

        for (int curr = 0; curr < n; curr++) {
            int currGroup = group[curr];
            for (int prev : beforeItems.get(curr)) {
                itemAdj.get(prev).add(curr);
                itemInDeg[curr]++;

                int prevGroup = group[prev];
                if (prevGroup != currGroup) {
                    groupAdj.get(prevGroup).add(currGroup);
                    groupInDeg[currGroup]++;
                }
            }
        }

        List<Integer> sortedGroups = topoSort(groupAdj, groupInDeg, totalGroups);
        if (sortedGroups.isEmpty()) {
            return new int[0];
        }

        List<Integer> sortedItems = topoSort(itemAdj, itemInDeg, n);
        if (sortedItems.isEmpty()) {
            return new int[0];
        }

        Map<Integer, List<Integer>> groupToItems = new HashMap<>(totalGroups * 2);
        for (int item : sortedItems) {
            groupToItems.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        int[] ans = new int[n];
        int idx = 0;
        for (int g : sortedGroups) {
            List<Integer> items = groupToItems.get(g);
            if (items != null) {
                for (int item : items) {
                    ans[idx++] = item;
                }
            }
        }
        return ans;
    }

    private List<Integer> topoSort(List<List<Integer>> adj, int[] inDeg, int size) {
        Deque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < size; i++) {
            if (inDeg[i] == 0) {
                q.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>(size);
        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);
            for (int v : adj.get(u)) {
                if (--inDeg[v] == 0) {
                    q.offer(v);
                }
            }
        }

        return order.size() == size ? order : Collections.emptyList();
    }
}