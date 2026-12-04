// Last updated: 12/4/2026, 6:03:12 PM
1class Solution {
2    public static void dfs(int node,ArrayList<ArrayList<Integer>> adjList,int visited[]){
3        visited[node]=1;
4        for(Integer i:adjList.get(node)){
5            if(visited[i]==0){
6                dfs(i,adjList,visited);
7            }
8        }
9    }
10    public int findCircleNum(int[][] isConnected) {
11        int v=isConnected.length;
12        ArrayList<ArrayList<Integer>> adjList=new ArrayList<ArrayList<Integer>>();
13        for(int i=0;i<v;i++){
14            adjList.add(new ArrayList<Integer>());
15        }
16        for(int i=0;i<v;i++){
17            for(int j=0;j<v;j++){
18                if(isConnected[i][j]==1&&i!=j){
19                    adjList.get(i).add(j);
20                    adjList.get(j).add(i);
21                }
22            }
23        }
24        int vis[]=new int[v];
25        int count=0;
26        for(int i=0;i<v;i++){
27            if(vis[i]==0){
28                count++;
29                dfs(i,adjList,vis);
30            }
31        }
32        return count;
33    }
34}