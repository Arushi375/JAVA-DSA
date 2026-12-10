// Last updated: 12/10/2026, 7:02:58 AM
1class Solution {
2    public int numEnclaves(int[][] grid) {
3        int m = grid.length;
4        int n = grid[0].length;
5
6        // Store boundary land coordinates
7        int[][] boundary = new int[2 * m + 2 * n][2];
8
9        int count = 0;
10
11        // Find all boundary land cells
12        for (int i = 0; i < m; i++) {
13            for (int j = 0; j < n; j++) {
14
15                if (grid[i][j] == 1 &&
16                    (i == 0 || j == 0 || i == m - 1 || j == n - 1)) {
17
18                    boundary[count][0] = i;
19                    boundary[count][1] = j;
20                    count++;
21                }
22            }
23        }
24
25        // Run DFS from every boundary land cell
26        for (int i = 0; i < count; i++) {
27            int r = boundary[i][0];
28            int c = boundary[i][1];
29
30            dfs(r, c, grid);
31        }
32
33        // Count remaining land cells
34        int ans = 0;
35
36        for (int i = 0; i < m; i++) {
37            for (int j = 0; j < n; j++) {
38                if (grid[i][j] == 1) {
39                    ans++;
40                }
41            }
42        }
43
44        return ans;
45    }
46
47    public void dfs(int r, int c, int[][] grid) {
48
49        int m = grid.length;
50        int n = grid[0].length;
51
52        // Boundary check + water check
53        if (r < 0 || c < 0 || r >= m || c >= n || grid[r][c] == 0) {
54            return;
55        }
56
57        // Mark visited
58        grid[r][c] = 0;
59
60        // Explore all 4 directions
61        dfs(r + 1, c, grid);
62        dfs(r - 1, c, grid);
63        dfs(r, c + 1, grid);
64        dfs(r, c - 1, grid);
65    }
66}