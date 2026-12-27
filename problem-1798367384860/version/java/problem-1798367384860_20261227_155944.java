// Last updated: 12/27/2026, 3:59:44 PM
1class Solution {
2    public int[][] highestPeak(int[][] isWater) {
3        int n=isWater.length;
4        int m=isWater[0].length;
5        int [][] vis=new int [n][m];
6        int [][] dist=new int [n][m];
7
8        Queue<int[]> q=new LinkedList<>();
9
10        //insert all cells containing 0's
11        for(int i=0;i<n;i++){
12            for(int j=0;j<m;j++){
13                if(isWater[i][j]==1){
14                    q.add(new int []{i,j,0});
15                    vis[i][j]=1;
16                }
17            }
18        }
19
20        int []delrow={-1,0,1,0};
21        int []delcol={0,1,0,-1};
22
23        while(!q.isEmpty()){
24            int []curr=q.poll();
25            int row=curr[0];
26            int col=curr[1];
27            int steps=curr[2];
28
29            dist[row][col]=steps;
30
31            for(int i=0;i<4;i++){
32                int nr=row+delrow[i];
33                int nc=col+delcol[i];
34                if (nr >= 0 && nr < n &&
35                    nc >= 0 && nc < m &&
36                    vis[nr][nc] == 0){
37                        vis[nr][nc]=1;
38                        q.add(new int[]{
39                            nr,nc,steps+1
40                        });
41                    }
42            }
43            
44        }
45        return dist;
46    }
47}