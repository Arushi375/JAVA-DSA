// Last updated: 12/13/2026, 10:54:11 PM
1
2
3class Solution {
4
5    public int orangesRotting(int[][] grid) {
6
7        int n = grid.length;
8        int m = grid[0].length;
9
10        // Queue stores {row, col, time}
11        Queue<int[]> q = new LinkedList<>();
12
13        int[][] visited = new int[n][m];
14
15        // Four directions: up, right, down, left
16        int[] drow = {-1, 0, 1, 0};
17        int[] dcol = {0, 1, 0, -1};
18
19        // Initially insert all rotten oranges
20        for (int i = 0; i < n; i++) {
21            for (int j = 0; j < m; j++) {
22
23                if (grid[i][j] == 2) {
24                    q.add(new int[]{i, j, 0});
25                    visited[i][j] = 2;
26                }
27            }
28        }
29
30        int time = 0;
31
32        // BFS traversal
33        while (!q.isEmpty()) {
34
35            int[] curr = q.poll();
36
37            int row = curr[0];
38            int col = curr[1];
39            int t = curr[2];
40
41            time = Math.max(time, t);
42
43            // Visit four neighbours
44            for (int i = 0; i < 4; i++) {
45
46                int nrow = row + drow[i];
47                int ncol = col + dcol[i];
48
49                // Check boundaries
50                if (nrow >= 0 && nrow < n &&
51                    ncol >= 0 && ncol < m) {
52
53                    // Check fresh and unvisited
54                    if (grid[nrow][ncol] == 1 &&
55                        visited[nrow][ncol] != 2) {
56
57                        visited[nrow][ncol] = 2;
58
59                        q.add(new int[]{
60                            nrow, ncol, t + 1
61                        });
62                    }
63                }
64            }
65        }
66
67        // Check if any fresh orange remains
68        for (int i = 0; i < n; i++) {
69            for (int j = 0; j < m; j++) {
70
71                if (grid[i][j] == 1 &&
72                    visited[i][j] != 2) {
73                    return -1;
74                }
75            }
76        }
77
78        return time;
79    }
80}