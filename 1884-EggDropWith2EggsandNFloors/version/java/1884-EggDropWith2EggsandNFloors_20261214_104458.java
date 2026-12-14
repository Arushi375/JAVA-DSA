// Last updated: 12/14/2026, 10:44:58 AM
1class Solution {
2    public int twoEggDrop(int n) {
3        
4        int [][]dp=new int [3][n+1];
5        dp[2][0]=0;
6        dp[2][1]=1;
7        for(int i=1;i<=n;i++){
8            dp[1][i]=i;
9        }
10        for(int f=2;f<=n;f++){
11            dp[2][f]=Integer.MAX_VALUE;
12            for(int x=1;x<=f;x++){
13                int eggBreak=dp[1][x-1];
14                int notBreak=dp[2][f-x];
15                int worst=Math.max(eggBreak,notBreak);
16                int moves=1+worst;
17                dp[2][f]=Math.min(dp[2][f],moves);
18            }
19        }
20        return dp[2][n];
21    }
22}