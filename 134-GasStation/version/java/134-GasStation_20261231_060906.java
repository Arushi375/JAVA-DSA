// Last updated: 12/31/2026, 6:09:06 AM
1class Solution {
2    public int canCompleteCircuit(int[] gas, int[] cost) {
3        if(Arrays.stream(gas).sum()<Arrays.stream(cost).sum()){
4            return -1;
5        }
6        int total=0;
7        int start=0;
8        for(int i=0;i<cost.length;i++){
9            total+=(gas[i]-cost[i]);
10            if(total<0){
11                total=0;
12                start=i+1;
13            }
14        }
15        return start;
16    }
17}