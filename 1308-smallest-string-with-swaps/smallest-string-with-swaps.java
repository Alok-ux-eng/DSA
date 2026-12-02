class Solution {

    Map<Integer, List<Integer>> graph = new HashMap<>();
    boolean[] visited;

    public String smallestStringWithSwaps(
        String s, List<List<Integer>> pairs) {

        int n = s.length();
        visited = new boolean[n];

        for (List<Integer> pair : pairs) {

            int u = pair.get(0);
            int v = pair.get(1);

            graph.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
            graph.computeIfAbsent(v, k -> new ArrayList<>()).add(u);
        }

        char[] ans = s.toCharArray();

        for (int i = 0; i < n; i++) {

            if (!visited[i]) {

                List<Integer> indices = new ArrayList<>();
                List<Character> chars = new ArrayList<>();

                dfs(i, indices, chars, s);

                Collections.sort(indices);

                Collections.sort(chars);

                for (int j = 0; j < indices.size(); j++) {
                    ans[indices.get(j)] = chars.get(j);
                }
            }
        }

        return new String(ans);
    }

    public void dfs(int node, List<Integer> indices,
                    List<Character> chars, String s) {

        visited[node] = true;

        indices.add(node);
        chars.add(s.charAt(node));

        for (int next : graph.getOrDefault(node,
                                            new ArrayList<>())) {

            if (!visited[next]) {
                dfs(next, indices, chars, s);
            }
        }
    }
}

