// Last updated: 12/16/2026, 5:22:16 PM
1class Solution {
2    public int[] findOrder(int numCourses, int[][] prerequisites) {
3        ArrayList<Integer>[] graph = new ArrayList[numCourses];
4        for (int i = 0; i < numCourses; i++) {
5            graph[i] = new ArrayList<>();
6        }
7        for(int []p:prerequisites){
8            int a=p[0];
9            int b=p[1];
10            graph[b].add(a);
11        }
12        boolean []vis=new boolean[numCourses];
13        int []pathVis=new int [numCourses];
14        Stack<Integer> stk=new Stack<Integer>();
15        for(int i=0;i<numCourses ;i++){
16            if(!vis[i]){
17                if(dfs(i,vis,pathVis,graph,stk)){
18                    return new int[0];
19                }
20            }
21        }
22        int []ans=new int [numCourses];
23        int i=0;
24        while(!stk.isEmpty()){
25            ans[i++]=stk.pop();
26        }
27        return ans;
28    }
29    public boolean dfs(int node,boolean []vis,int []pathVis,ArrayList <Integer>[]graph,Stack<Integer> stk){
30        vis[node]=true;
31        pathVis[node]=1;
32        for(int adj:graph[node]){
33            if(!vis[adj]){
34                if(dfs(adj,vis,pathVis,graph,stk)){
35                    return true;
36                }
37            }
38            else if (pathVis[adj] == 1) {
39                return true;
40            }
41        }
42        pathVis[node] = 0;
43
44        stk.push(node);
45
46        return false;
47    }
48}