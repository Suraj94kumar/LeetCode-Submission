import java.util.*;

class Solution {

    Map<Integer, List<Integer>> graph = new HashMap<>();
    Map<Integer, Integer> indegree = new HashMap<>();
    List<int[]> result = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        for (int[] p : pairs) {

            graph.computeIfAbsent(p[0], k -> new ArrayList<>()).add(p[1]);

            indegree.put(p[1], indegree.getOrDefault(p[1], 0) + 1);
        }

        int start = pairs[0][0];

        for (int node : graph.keySet()) {

            int out = graph.get(node).size();
            int in = indegree.getOrDefault(node, 0);

            if (out - in == 1) {
                start = node;
                break;
            }
        }

        dfs(start);

        Collections.reverse(result);

        return result.toArray(new int[result.size()][]);
    }

    void dfs(int node) {

        List<Integer> edges = graph.get(node);

        while (edges != null && !edges.isEmpty()) {

            int next = edges.remove(edges.size() - 1);

            dfs(next);

            result.add(new int[]{node, next});
        }
    }
}