// Last updated: 12/3/2026, 11:42:18 PM
1
2
3
4class Solution {
5
6    public int minCost(int n, int[] cuts) {
7
8        int m = cuts.length;
9
10        Arrays.sort(cuts);
11
12        int[] arr = new int[m + 2];
13
14        arr[0] = 0;
15        arr[m + 1] = n;
16
17        for (int i = 0; i < m; i++) {
18            arr[i + 1] = cuts[i];
19        }
20
21        int[][] dp = new int[m + 2][m + 2];
22
23        // Bottom-up DP
24        for (int i = m; i >= 1; i--) {
25
26            for (int j = i; j <= m; j++) {
27
28                int mini = Integer.MAX_VALUE;
29
30                // Try every possible first cut
31                for (int k = i; k <= j; k++) {
32
33                    int cost = arr[j + 1] - arr[i - 1]
34                             + dp[i][k - 1]
35                             + dp[k + 1][j];
36
37                    mini = Math.min(mini, cost);
38                }
39
40                dp[i][j] = mini;
41            }
42        }
43
44        return dp[1][m];
45    }
46}
47