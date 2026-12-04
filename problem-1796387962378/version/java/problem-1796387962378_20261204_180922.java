// Last updated: 12/4/2026, 6:09:22 PM
1class Solution {
2    public int findCircleNum(int[][] isConnected) {
3        int n=isConnected.length;
4        int count=0;
5        int []visited=new int[n];
6        for(int i=0;i<n;i++){
7            if(visited[i]==0){
8                count++;
9                dfs(n,i,isConnected,visited);
10            }
11        }
12        return count;
13    }
14    public static void dfs(int n,int node,int [][]isConnected,int []visited){
15        visited[node]=1;
16        for(int neighbour=0;neighbour<n;neighbour++){
17            if(visited[neighbour]==0&&isConnected[node][neighbour]==1){
18                dfs(n,neighbour,isConnected,visited);
19            }
20        }
21    }
22}