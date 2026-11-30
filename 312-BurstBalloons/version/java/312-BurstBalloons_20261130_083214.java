// Last updated: 11/30/2026, 8:32:14 AM
1class Solution {
2    public int maxCoins(int[] nums) {
3        int n = nums.length;
4int[] a = new int[n + 2];
5a[0] = 1;
6a[n + 1] = 1;
7for (int i = 0; i < n; i++) a[i + 1] = nums[i];
8int[][] memo = new int[n + 2][n + 2];
9for (int[] row : memo) Arrays.fill(row, -1);
10return solve(0, n + 1, a, memo);
11    }
12
13    private int solve(int i, int j, int[] a, int[][] memo) {
14if (i + 1 == j) return 0;
15if (memo[i][j] != -1) return memo[i][j];
16int best = 0;
17for (int k = i + 1; k < j; k++) {
18int coins = a[i] * a[k] * a[j]
19+ solve(i, k, a, memo)
20+ solve(k, j, a, memo);
21best = Math.max(best, coins);
22}
23return memo[i][j] = best;
24}
25}