class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int totalGroups = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = totalGroups++;
            }
        }

        List<List<Integer>> groupGraph = new ArrayList<>(totalGroups);
        int[] groupInDegree = new int[totalGroups];
        for (int g = 0; g < totalGroups; g++) {
            groupGraph.add(new ArrayList<>());
        }

        List<List<Integer>> itemGraph = new ArrayList<>(n);
        int[] itemInDegree = new int[n];
        List<List<Integer>> itemsInGroup = new ArrayList<>(totalGroups);
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }
        for (int g = 0; g < totalGroups; g++) {
            itemsInGroup.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            itemsInGroup.get(group[i]).add(i);
            for (int prev : beforeItems.get(i)) {
                itemGraph.get(prev).add(i);
                itemInDegree[i]++;

                int gPrev = group[prev];
                int gCurr = group[i];
                if (gPrev != gCurr) {
                    groupGraph.get(gPrev).add(gCurr);
                    groupInDegree[gCurr]++;
                }
            }
        }

        List<Integer> groupOrder = topoSort(groupGraph, groupInDegree, totalGroups);
        if (groupOrder.isEmpty()) {
            return new int[0];
        }

        List<Integer> itemOrder = topoSort(itemGraph, itemInDegree, n);
        if (itemOrder.isEmpty()) {
            return new int[0];
        }

        Map<Integer, List<Integer>> orderedByGroup = new HashMap<>(totalGroups * 2);
        for (int g = 0; g < totalGroups; g++) {
            orderedByGroup.put(g, new ArrayList<>());
        }
        for (int item : itemOrder) {
            orderedByGroup.get(group[item]).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            for (int item : orderedByGroup.get(g)) {
                result[idx++] = item;
            }
        }
        return result;
    }

    private List<Integer> topoSort(List<List<Integer>> adj, int[] inDegree, int size) {
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < size; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>(size);
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);
            for (int next : adj.get(curr)) {
                inDegree[next]--;
                if (inDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order.size() == size ? order : Collections.emptyList();
    }
}