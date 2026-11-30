// Last updated: 11/30/2026, 8:47:21 AM
1class Solution {
2    public int maxCoins(int[] nums) {
3        int n = nums.length;
4        int[] a = new int[n + 2];
5        a[0] = 1;
6        a[n + 1] = 1;
7        for (int i = 0; i < n; i++) a[i + 1] = nums[i];
8        int[][] dp = new int[n + 2][n + 2];
9        for(int i=n;i>=1;i--){
10            for(int j=1;j<=n;j++){
11                if(i>j) continue;
12                int best = 0;
13                for (int ind = i ; ind <= j; ind++) {
14                int coins = a[i-1] * a[ind] * a[j+1]
15                            + dp[i][ind-1]
16                            + dp[ind+1][j];
17                best = Math.max(best, coins);
18                }
19                dp[i][j] = best;
20            }
21            
22        }
23         return dp[1][n];
24    }
25   
26}