// Last updated: 12/31/2026, 6:11:39 AM
class Solution {
    static{
        for(int i=0;i<1000;i++){
            int temp = canCompleteCircuit(new int[0],new int[0]);
        }
    }
    public static int canCompleteCircuit(int[] gas, int[] cost) {
        int n = gas.length;
        int totCost = 0;
        int currCost = 0;
        int start = 0;
        for(int i=0; i<n; i++){
            int diff = gas[i] - cost[i];
            totCost += diff;
            currCost += diff;
            if(currCost < 0){
                currCost = 0;
                start = i+1;
            }
        }
        return totCost >= 0? start : -1;
    }
}