// Last updated: 12/11/2026, 9:11:51 PM
1
2class Solution {
3
4    public void solve(char[][] board) {
5
6        int m = board.length;
7        int n = board[0].length;
8
9        // Store boundary O coordinates
10        int[][] boundary = new int[2 * m + 2 * n][2];
11        int count = 0;
12
13        // Find all boundary O cells
14        for (int i = 0; i < m; i++) {
15            for (int j = 0; j < n; j++) {
16
17                if (board[i][j] == 'O' &&
18                    (i == 0 || j == 0 || i == m - 1 || j == n - 1)) {
19
20                    boundary[count][0] = i;
21                    boundary[count][1] = j;
22                    count++;
23                }
24            }
25        }
26
27        // Run DFS from every boundary O
28        for (int i = 0; i < count; i++) {
29
30            int r = boundary[i][0];
31            int c = boundary[i][1];
32
33            dfs(r, c, board);
34        }
35
36        // Capture surrounded regions and restore safe regions
37        for (int i = 0; i < m; i++) {
38            for (int j = 0; j < n; j++) {
39
40                if (board[i][j] == 'O') {
41                    board[i][j] = 'X';
42                }
43                else if (board[i][j] == '#') {
44                    board[i][j] = 'O';
45                }
46            }
47        }
48    }
49
50    public void dfs(int r, int c, char[][] board) {
51
52        int m = board.length;
53        int n = board[0].length;
54
55        // Boundary check and X check
56        if (r < 0 || c < 0 || r >= m || c >= n ||
57            board[r][c] != 'O') {
58            return;
59        }
60
61        // Mark as safe
62        board[r][c] = '#';
63
64        // Explore 4 directions
65        dfs(r + 1, c, board);
66        dfs(r - 1, c, board);
67        dfs(r, c + 1, board);
68        dfs(r, c - 1, board);
69    }
70}
71