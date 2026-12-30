// Last updated: 12/30/2026, 7:40:04 PM
1class Solution {
2    public int findContentChildren(int[] g, int[] s) {
3        Arrays.sort(g);
4        Arrays.sort(s);
5        int child=0;
6        int cookie=0;
7        int n=s.length;
8        while(cookie<n&&child<g.length){
9            if(s[cookie]>=g[child]){
10                child++;
11                cookie++;
12            }
13            else{
14                cookie++;
15            }
16        }
17        return child;
18    }
19}