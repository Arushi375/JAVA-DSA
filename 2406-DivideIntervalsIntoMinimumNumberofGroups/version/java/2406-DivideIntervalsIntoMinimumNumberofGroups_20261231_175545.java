// Last updated: 12/31/2026, 5:55:45 PM
1class Solution {
2    public int minGroups(int[][] intervals) {
3        int count=0;
4        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
5        PriorityQueue<Integer> pq=new PriorityQueue<>();
6
7        for(int []i:intervals){
8            if(!pq.isEmpty()&&pq.peek()<i[0]){
9               pq.poll();
10            }
11            pq.offer(i[1]);
12        }
13        return pq.size();
14    }
15}