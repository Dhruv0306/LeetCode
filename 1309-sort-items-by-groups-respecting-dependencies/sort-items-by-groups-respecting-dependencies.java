class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for (int i = 0; i < n; i++)
            if (group[i] < 0)
                group[i] = m + i;
        List<List<Integer>> beforeGroups = new ArrayList<>();
        for (int g = 0; g < m + n; g++)
            beforeGroups.add(new ArrayList<>());
        for (int i = 0; i < n; i++)
            for (int j : beforeItems.get(i))
                if (group[j] != group[i])
                    beforeGroups.get(group[i]).add(group[j]);

        List<Integer> items = toposort(beforeItems), groups = toposort(beforeGroups);
        if (items.isEmpty() || groups.isEmpty())
            return new int[0];
        int[] rank = new int[m + n];
        for (int r = 0; r < m + n; r++)
            rank[groups.get(r)] = r;
        items.sort(Comparator.comparingInt(i -> rank[group[i]]));

        int[] res = new int[n];
        for (int i = 0; i < n; i++)
            res[i] = items.get(i);
        return res;
    }

    private List<Integer> toposort(List<List<Integer>> before) {
        int n = before.size();
        List<List<Integer>> after = new ArrayList<>();
        for (int v = 0; v < n; v++)
            after.add(new ArrayList<>());
        int[] need = new int[n];
        List<Integer> ready = new ArrayList<>();
        for (int v = 0; v < n; v++) {
            need[v] = before.get(v).size();
            for (int u : before.get(v))
                after.get(u).add(v);
            if (need[v] == 0)
                ready.add(v);
        }
        for (int k = 0; k < ready.size(); k++)
            for (int v : after.get(ready.get(k)))
                if (--need[v] == 0)
                    ready.add(v);
        return ready.size() == n ? ready : List.of();
    }
}