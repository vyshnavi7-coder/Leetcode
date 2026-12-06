import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> outDeg = new HashMap<>();
        Map<Integer, Integer> inDeg = new HashMap<>();

        for (int[] p : pairs) {
            adj.computeIfAbsent(p[0], k -> new ArrayDeque<>()).addLast(p[1]);
            outDeg.put(p[0], outDeg.getOrDefault(p[0], 0) + 1);
            inDeg.put(p[1], inDeg.getOrDefault(p[1], 0) + 1);
        }

        int start = pairs[0][0];
        for (int u : outDeg.keySet()) {
            if (outDeg.getOrDefault(u, 0) - inDeg.getOrDefault(u, 0) == 1) {
                start = u;
                break;
            }
        }

        List<int[]> path = new ArrayList<>();
        dfs(start, adj, path);
        Collections.reverse(path);

        return path.toArray(new int[pairs.length][2]);
    }

    private void dfs(int u, Map<Integer, Deque<Integer>> adj, List<int[]> path) {
        Deque<Integer> neighbors = adj.get(u);
        while (neighbors != null && !neighbors.isEmpty()) {
            int v = neighbors.pollFirst();
            dfs(v, adj, path);
            path.add(new int[]{u, v});
        }
    }
}
