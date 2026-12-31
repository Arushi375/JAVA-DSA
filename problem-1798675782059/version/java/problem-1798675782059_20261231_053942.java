// Last updated: 12/31/2026, 5:39:42 AM
1class Solution {
2    public boolean canReach(int[] arr, int start) {
3        if(start<0||start>=arr.length||arr[start]<0){
4            return false;
5        }
6        if(arr[start]==0){
7            return true;
8        }
9        int reach = arr[start];
10        arr[start]=-1;
11        return canReach(arr,start+reach)||canReach(arr,start-reach);
12
13    }
14}