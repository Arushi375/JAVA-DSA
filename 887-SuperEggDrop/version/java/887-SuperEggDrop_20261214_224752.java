// Last updated: 12/14/2026, 10:47:52 PM
1class Solution {
2    public int superEggDrop(int k, int n) {
3        int [][]dp=new int [k+1][n+1];
4        for(int i=1;i<=n;i++){
5            dp[1][i]=i;
6        }
7        for(int i=1;i<=k;i++){
8            dp[i][1]=1;
9        }
10        for(int e=2;e<=k;e++){
11            for(int f=2;f<=n;f++){
12                dp[e][f]=Integer.MAX_VALUE;
13                int high=f;
14                int low=1;
15                while(low<high){
16                    int mid=low+(high-low)/2;
17                    if(dp[e-1][mid-1]>=dp[e][f-mid]){
18                        high=mid;
19                    }
20                    else{
21                        low=mid+1;
22                    }
23                }
24                    int eggBreak=dp[e-1][low-1];
25                    int notEggBreak=dp[e][f-low];
26                    int best=1+Math.max(eggBreak,notEggBreak);
27                    dp[e][f]=Math.min(dp[e][f],best);
28            }
29        }
30        return dp[k][n];
31    }
32}