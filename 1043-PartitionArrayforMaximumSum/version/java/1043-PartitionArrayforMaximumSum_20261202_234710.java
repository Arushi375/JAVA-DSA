// Last updated: 12/2/2026, 11:47:10 PM
1class Solution {
2
3    public int maxSumAfterPartitioning(int[] arr, int k) {
4
5        int n = arr.length;
6
7        int[] dp = new int[n + 1];
8
9        dp[n] = 0;
10
11        for (int index = n - 1; index >= 0; index--) {
12
13            int maxElement = Integer.MIN_VALUE;
14            int length = 0;
15            int maxAns = 0;
16
17            for (int j = index; j < Math.min(n, index + k); j++) {
18
19                length++;
20
21                maxElement = Math.max(maxElement, arr[j]);
22
23                int sum = (length * maxElement)
24                          + dp[j + 1];
25
26                maxAns = Math.max(maxAns, sum);
27            }
28
29            dp[index] = maxAns;
30        }
31
32        return dp[0];
33    }
34}