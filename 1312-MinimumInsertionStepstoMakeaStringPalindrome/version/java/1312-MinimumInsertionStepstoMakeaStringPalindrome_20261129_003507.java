// Last updated: 11/29/2026, 12:35:07 AM
1class Solution {
2    public int minInsertions(String s) {
3        String text1=s;
4        String text2 = new StringBuilder(s).reverse().toString();
5
6        int n=text1.length();
7        int m=text2.length();
8        int [] prev=new int[m+1];
9        int [] curr=new int[m+1];
10        for(int i=1;i<=n;i++){
11            for(int j=1;j<=m;j++){
12                if(text1.charAt(i-1)==text2.charAt(j-1)){
13                curr[j]=1+prev[j-1];
14                }
15                else{
16                    curr[j]=Math.max(prev[j],curr[j-1]);
17                }
18            }
19            int[] tmp = prev;
20            prev = curr;
21            curr = tmp;
22        }
23        return s.length()-prev[m];
24    }
25}