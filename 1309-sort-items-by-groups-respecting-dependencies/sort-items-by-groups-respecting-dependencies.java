import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int groupGroupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupGroupId++;
            }
        }

        Map<Integer, List<Integer>> groupGraph = new HashMap<>();
        Map<Integer, List<Integer>> itemGraph = new HashMap<>();
        int[] groupIndegree = new int[groupGroupId];
        int[] itemIndegree = new int[n];

        for (int i = 0; i < groupGroupId; i++) {
            groupGraph.put(i, new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            itemGraph.put(i, new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            int toGroup = group[i];
            for (int from : beforeItems.get(i)) {
                int fromGroup = group[from];
                if (fromGroup != toGroup) {
                    groupGraph.get(fromGroup).add(toGroup);
                    groupIndegree[toGroup]++;
                }
                itemGraph.get(from).add(i);
                itemIndegree[i]++;
            }
        }

        List<Integer> groupOrder = topologicalSort(groupGraph, groupIndegree, groupGroupId);
        if (groupOrder.isEmpty()) {
            return new int[0];
        }

        List<Integer> itemOrder = topologicalSort(itemGraph, itemIndegree, n);
        if (itemOrder.isEmpty()) {
            return new int[0];
        }

        Map<Integer, List<Integer>> orderedGroups = new HashMap<>();
        for (int item : itemOrder) {
            orderedGroups.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        int[] result = new int[n];
        int index = 0;
        for (int groupId : groupOrder) {
            List<Integer> itemsInGroup = orderedGroups.getOrDefault(groupId, new ArrayList<>());
            for (int item : itemsInGroup) {
                result[index++] = item;
            }
        }

        return result;
    }

    private List<Integer> topologicalSort(Map<Integer, List<Integer>> graph, int[] indegree, int count) {
        List<Integer> order = new ArrayList<>();
        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < count; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);
            if (graph.containsKey(curr)) {
                for (int next : graph.get(curr)) {
                    indegree[next]--;
                    if (indegree[next] == 0) {
                        queue.offer(next);
                    }
                }
            }
        }

        return order.size() == count ? order : new ArrayList<>();
    }
}
