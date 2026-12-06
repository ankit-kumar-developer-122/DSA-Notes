class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();

        for (int[] pair : pairs) {
            int start = pair[0];
            int end = pair[1];
            adj.computeIfAbsent(start, k -> new ArrayDeque<>()).addLast(end);
            outDegree.put(start, outDegree.getOrDefault(start, 0) + 1);
            inDegree.put(end, inDegree.getOrDefault(end, 0) + 1);
            inDegree.putIfAbsent(start, 0);
            outDegree.putIfAbsent(end, 0);
        }

        int startNode = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : outDegree.entrySet()) {
            int node = entry.getKey();
            int out = entry.getValue();
            int in = inDegree.getOrDefault(node, 0);
            if (out - in == 1) {
                startNode = node;
                break;
            }
        }

        List<Integer> nodePath = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(startNode);

        while (!stack.isEmpty()) {
            int curr = stack.peek();
            Deque<Integer> neighbors = adj.get(curr);
            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.pollFirst());
            } else {
                nodePath.add(stack.pop());
            }
        }

        Collections.reverse(nodePath);

        int m = pairs.length;
        int[][] result = new int[m][2];
        for (int i = 0; i < m; i++) {
            result[i][0] = nodePath.get(i);
            result[i][1] = nodePath.get(i + 1);
        }
        return result;
    }
}