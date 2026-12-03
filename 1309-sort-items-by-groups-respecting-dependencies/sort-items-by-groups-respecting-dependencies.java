class Solution {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Step 1: Assign unique group to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Step 2: Create graphs
        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[m];

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        // Step 3: Build graphs
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                if (group[prev] == group[i]) {
                    itemGraph[prev].add(i);
                    itemIndegree[i]++;
                } else {
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 4: Store items group-wise
        List<Integer>[] groupItems = new ArrayList[m];

        for (int i = 0; i < m; i++) {
            groupItems[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++) {
            groupItems[group[i]].add(i);
        }

        // Step 5: Topological sort of groups
        List<Integer> groupOrder =
            topoSort(groupGraph, groupIndegree, null);

        if (groupOrder.size() != m) {
            return new int[0];
        }

        // Step 6: Topological sort of items
        List<Integer> ans = new ArrayList<>();

        for (int g : groupOrder) {

            List<Integer> itemOrder =
                topoSort(itemGraph, itemIndegree, groupItems[g]);

            if (itemOrder.size() != groupItems[g].size()) {
                return new int[0];
            }

            ans.addAll(itemOrder);
        }

        // Step 7: Convert to array
        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            result[i] = ans.get(i);
        }

        return result;
    }

    // Kahn's Algorithm
    private List<Integer> topoSort(
        List<Integer>[] graph,
        int[] indegree,
        List<Integer> nodes
    ) {

        Queue<Integer> q = new LinkedList<>();

        if (nodes == null) {
            for (int i = 0; i < graph.length; i++) {
                if (indegree[i] == 0) {
                    q.offer(i);
                }
            }
        } else {
            for (int node : nodes) {
                if (indegree[node] == 0) {
                    q.offer(node);
                }
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!q.isEmpty()) {

            int curr = q.poll();
            result.add(curr);

            for (int next : graph[curr]) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    q.offer(next);
                }
            }
        }

        return result;
    }
}
