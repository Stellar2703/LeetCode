
import java.util.*;

class Solution {

    public void topt(
            int n,
            int[] indeg,
            List<List<Integer>> adj,
            List<Integer> ans) {
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (indeg[i] == 0)
                q.offer(i);
        }

        while (!q.isEmpty()) {
            int num = q.poll();
            ans.add(num);

            for (int node : adj.get(num)) {
                indeg[node]--;

                if (indeg[node] == 0) {
                    q.offer(node);
                }
            }
        }
    }

    public int[] sortItems(
            int n,
            int m,
            int[] group,
            List<List<Integer>> beforeItems) {

        // 1. Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        int totalGroups = m;

        // 2. Initialize adjacency lists
        List<List<Integer>> itemAdj = new ArrayList<>();
        List<List<Integer>> grpAdj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemAdj.add(new ArrayList<>());
        }

        for (int i = 0; i < totalGroups; i++) {
            grpAdj.add(new ArrayList<>());
        }

        // 3. Initialize indegree arrays
        int[] itemIndeg = new int[n];
        int[] grpIndeg = new int[totalGroups];

        // 4. Build both dependency graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                if (group[prev] == group[i]) {

                    // Same group: item dependency
                    itemAdj.get(prev).add(i);
                    itemIndeg[i]++;

                } else {

                    // Different groups: group dependency
                    grpAdj.get(group[prev]).add(group[i]);
                    grpIndeg[group[i]]++;
                }
            }
        }

        // 5. Topological sort of items
        List<Integer> itemOrder = new ArrayList<>();
        topt(n, itemIndeg, itemAdj, itemOrder);

        if (itemOrder.size() != n) {
            return new int[0];
        }

        // 6. Topological sort of groups
        List<Integer> grpOrder = new ArrayList<>();
        topt(totalGroups, grpIndeg, grpAdj, grpOrder);

        if (grpOrder.size() != totalGroups) {
            return new int[0];
        }

        // 7. Store sorted items inside their respective groups
        List<List<Integer>> itemsInGroup = new ArrayList<>();

        for (int i = 0; i < totalGroups; i++) {
            itemsInGroup.add(new ArrayList<>());
        }

        for (int item : itemOrder) {
            itemsInGroup.get(group[item]).add(item);
        }

        // 8. Construct final answer
        int[] ans = new int[n];
        int index = 0;

        for (int grp : grpOrder) {
            for (int item : itemsInGroup.get(grp)) {
                ans[index++] = item;
            }
        }

        return ans;
    }
}
