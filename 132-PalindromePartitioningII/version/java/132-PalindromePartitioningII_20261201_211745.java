// Last updated: 12/1/2026, 9:17:45 PM
1class Solution {
2    boolean isPalindrome(String s, int i, int j) {
3        while (i < j) {
4            if (s.charAt(i) != s.charAt(j)) {
5                return false;
6            }
7            i++;
8            j--;
9        }
10        return true;
11    }
12    public int minCut(String s) {
13        int []dp =new int [s.length()];
14        Arrays.fill(dp,-1);
15        if(s.length()==0){
16            return 0;
17        }
18        int n=s.length();
19        return solve(0,n,dp,s)-1;
20    }
21    public int solve(int i,int n ,int []dp,String s){
22        if(i==n){
23            return 0;
24        }
25        if(dp[i]!=-1){
26            return dp[i];
27        }
28        int minCost=Integer.MAX_VALUE;
29        for(int j=i;j<n;j++){
30            if (isPalindrome(s,i,j)){
31                int cost=1+solve(j+1,n,dp,s);
32                minCost = Math.min(minCost, cost);
33            }
34        }
35        return dp[i]=minCost;
36
37    }
38}