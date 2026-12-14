// Last updated: 12/14/2026, 9:29:16 AM
1
2class Solution {
3    public boolean canFinish(int numCourses, int[][] prerequisites) {
4
5        // Create adjacency list
6        ArrayList<Integer>[] graph = new ArrayList[numCourses];
7
8        for (int i = 0; i < numCourses; i++) {
9            graph[i] = new ArrayList<>();
10        }
11
12        // Build directed graph: b -> a
13        for (int[] p : prerequisites) {
14            int a = p[0];
15            int b = p[1];
16
17            graph[b].add(a);
18        }
19
20        int[] vis = new int[numCourses];
21        int[] pathVis = new int[numCourses];
22
23        // Check all components
24        for (int i = 0; i < numCourses; i++) {
25
26            if (vis[i] == 0) {
27
28                if (dfs(i, vis, pathVis, graph)) {
29                    return false;
30                }
31            }
32        }
33
34        return true;
35    }
36
37    public boolean dfs(int node, int[] vis,
38                       int[] pathVis,
39                       ArrayList<Integer>[] graph) {
40
41        vis[node] = 1;
42        pathVis[node] = 1;
43
44        for (int adj : graph[node]) {
45
46            // If not visited
47            if (vis[adj] == 0) {
48
49                if (dfs(adj, vis, pathVis, graph)) {
50                    return true;
51                }
52            }
53
54            // If already in current DFS path
55            else if (pathVis[adj] == 1) {
56                return true;
57            }
58        }
59
60        // Backtracking
61        pathVis[node] = 0;
62
63        return false;
64    }
65}
66