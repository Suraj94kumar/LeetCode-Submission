class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        int total = m;

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = total++;
            }
        }

        List<Integer>[] groupItems = new ArrayList[total];

        for (int i = 0; i < total; i++) {
            groupItems[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++) {
            groupItems[group[i]].add(i);
        }

        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[total];

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < total; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        int[] itemDegree = new int[n];
        int[] groupDegree = new int[total];

        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                if (group[i] == group[prev]) {
                    itemGraph[prev].add(i);
                    itemDegree[i]++;
                } else {
                    groupGraph[group[prev]].add(group[i]);
                    groupDegree[group[i]]++;
                }
            }
        }

        List<Integer> groupOrder =
            topo(groupGraph, groupDegree, total);

        if (groupOrder.size() != total) {
            return new int[0];
        }

        List<Integer> ans = new ArrayList<>();

        for (int g : groupOrder) {

            List<Integer> items = groupItems[g];

            List<Integer> order =
                topoItems(itemGraph, itemDegree, items);

            if (order.size() != items.size()) {
                return new int[0];
            }

            ans.addAll(order);
        }

        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            result[i] = ans.get(i);
        }

        return result;
    }

    private List<Integer> topo(
        List<Integer>[] graph, int[] degree, int n) {

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (degree[i] == 0) {
                q.offer(i);
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!q.isEmpty()) {

            int node = q.poll();
            result.add(node);

            for (int next : graph[node]) {
                degree[next]--;

                if (degree[next] == 0) {
                    q.offer(next);
                }
            }
        }

        return result;
    }

    private List<Integer> topoItems(
        List<Integer>[] graph,
        int[] degree,
        List<Integer> items) {

        Queue<Integer> q = new LinkedList<>();

        for (int item : items) {
            if (degree[item] == 0) {
                q.offer(item);
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!q.isEmpty()) {

            int node = q.poll();
            result.add(node);

            for (int next : graph[node]) {
                degree[next]--;

                if (degree[next] == 0) {
                    q.offer(next);
                }
            }
        }

        return result;
    }
}