// Last updated: 12/5/2026, 10:51:00 PM
1class Solution {
2    public int coinChange(int[] coins, int amount) {
3        int [][]dp=new int[coins.length][amount+1];
4        if(amount==0){
5            return 0;
6        }
7        for(int t=0;t<=amount;t++){
8            if(t%coins[0]==0){
9                dp[0][t]=t/coins[0];
10            }
11            else{
12                dp[0][t]=Integer.MAX_VALUE;
13            }
14        }
15        for(int i=0;i<=amount;i++){
16            for(int j=1;j<coins.length;j++){
17                int notTake=dp[j-1][i];
18                int take=Integer.MAX_VALUE;
19                if(i>=coins[j]){
20                    int res=dp[j][i-coins[j]];
21                    if(res!=Integer.MAX_VALUE){
22                        take=1+res;
23                    }
24                }
25                dp[j][i]=Math.min(take,notTake);
26            }
27        }
28        return dp[coins.length-1][amount]==Integer.MAX_VALUE?-1:dp[coins.length-1][amount];
29    }
30}