// Last updated: 12/6/2026, 12:01:43 PM
1class Solution {
2    public void dfs(int [][]image,int color,int i,int j,int og){
3        int m=image.length;
4        int n=image[0].length;
5        if(i<0||j<0||i>=m||j>=n||image[i][j]==color||image[i][j]!=og){return ;}
6        image[i][j]=color;
7        dfs(image,color,i-1,j,og);
8        dfs(image,color,i+1,j,og);
9        dfs(image,color,i,j-1,og);
10        dfs(image,color,i,j+1,og);
11    }
12    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
13        int m=image.length;
14        int n=image[0].length;
15        int count=0;
16        int org=image[sr][sc];
17        for(int i=0;i<m;i++){
18            for(int j=0;j<n;j++){
19                if(image[sr][sc]!=color){
20                    count++;
21                    dfs(image,color,sr,sc,org);
22                    if(count==1){
23                        break;
24                    }
25                    
26                }
27            }
28        }
29        return image;
30    }
31}