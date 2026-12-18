// Last updated: 12/18/2026, 11:12:31 PM
1class Solution {
2    public List<Integer> eventualSafeNodes(int[][] graph) {
3        int n=graph.length;
4        List<List<Integer>> rev=new ArrayList<>();
5        for(int i=0;i<n;i++){
6            rev.add(new ArrayList<>());
7
8        }
9        int []outdegree=new int [n];
10        boolean []safe=new boolean [n];
11        Queue<Integer> q = new LinkedList<>();
12        List<Integer> ans = new ArrayList<>();
13        for(int i=0;i<n;i++){
14            for(int v:graph[i]){
15                rev.get(v).add(i);
16            }
17            outdegree[i]=graph[i].length;
18            if(outdegree[i]==0){
19                q.offer(i);
20            }
21        }
22        while(!q.isEmpty()){
23            int u=q.poll();
24            safe[u]=true;
25            for(int v:rev.get(u)){
26                outdegree[v]--;
27                if(outdegree[v]==0){
28                    q.offer(v);
29                }
30            }
31        }
32        for (int i = 0; i < n; i++) {
33            if (safe[i]) {
34                ans.add(i);
35            }
36        }
37        return ans;
38    }
39}