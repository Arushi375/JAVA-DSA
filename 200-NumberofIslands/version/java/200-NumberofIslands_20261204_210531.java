// Last updated: 12/4/2026, 9:05:31 PM
1class Solution {
2    public void dfs(int i,int j,char[][]grid,int [][]visited){
3        if(i<0||j<0||i>=grid.length||j>=grid[0].length||grid[i][j]!='1'||visited[i][j] == 1){
4            return ;
5        }
6        visited[i][j]=1;
7        dfs(i+1,j,grid,visited);
8        dfs(i-1,j,grid,visited);
9        dfs(i,j+1,grid,visited);
10        dfs(i,j-1,grid,visited);
11    }
12    public int numIslands(char[][] grid) {
13        int n=grid.length;
14        int m=grid[0].length;
15        int count=0;
16        int visited[][]=new int[n][m];
17        for(int i=0;i<n;i++){
18            for(int j=0;j<m;j++){
19                if(visited[i][j]==0&&grid[i][j]=='1'){
20                    count++;
21                    dfs(i,j,grid,visited);
22                }
23            }
24        }
25        return count;
26    }
27}