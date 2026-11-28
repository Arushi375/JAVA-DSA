// Last updated: 11/29/2026, 2:11:00 AM
1class Solution {
2    public int minDistance(String word1, String word2) {
3
4        // Keep the shorter string in columns
5        if(word1.length() < word2.length()){
6            String temp = word1;
7            word1 = word2;
8            word2 = temp;
9        }
10
11        int n = word1.length();
12        int m = word2.length();
13
14        int[] curr = new int[m+1];
15        int[] prev = new int[m+1];
16
17        for(int i=1; i<=n; i++){
18            for(int j=1; j<=m; j++){
19                if(word1.charAt(i-1) == word2.charAt(j-1)){
20                    curr[j] = 1 + prev[j-1];
21                }
22                else{
23                    curr[j] = Math.max(curr[j-1], prev[j]);
24                }
25            }
26
27            int[] tmp = prev;
28            prev = curr;
29            curr = tmp;
30        }
31
32        int ans = (n-prev[m]) + (m-prev[m]);
33        return ans;
34    }
35}