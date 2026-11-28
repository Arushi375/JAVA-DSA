// Last updated: 11/29/2026, 2:07:18 AM
1class Solution {
2    public int minDistance(String word1, String word2) {
3        int n=word1.length();
4        int m=word2.length();
5        if(n==0&&m==0){
6            return 0;
7        }
8        if(n==0){
9            return m;
10        }
11        if(m==0){
12            return n;
13        }
14
15        int []curr=new int [m+1];
16        int []prev=new int [m+1];
17        for(int i=1;i<=n;i++){
18            for(int j=1;j<=m;j++){
19                if(word1.charAt(i-1)==word2.charAt(j-1)){
20                    curr[j]=1+prev[j-1];
21                }
22                else{
23                    curr[j]=Math.max(curr[j-1],prev[j]);
24                }
25            }
26            int[] tmp = prev;
27            prev = curr;
28            curr = tmp;
29        }
30        int ans=(n-prev[m])+(m-prev[m]);
31        return ans;
32    }
33}