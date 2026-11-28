// Last updated: 11/28/2026, 11:28:06 PM
1class Solution {
2    public int longestCommonSubsequence(String text1, String text2) {
3        int n=text1.length();
4        int m=text2.length();
5        int [] prev=new int[m+1];
6        int [] curr=new int[m+1];
7        for(int i=1;i<=n;i++){
8            for(int j=1;j<=m;j++){
9                if(text1.charAt(i-1)==text2.charAt(j-1)){
10                curr[j]=1+prev[j-1];
11                }
12                else{
13                    curr[j]=Math.max(prev[j],curr[j-1]);
14                }
15            }
16            int[] tmp = prev;
17            prev = curr;
18            curr = tmp;
19        }
20        return prev[m];
21    }
22    
23}