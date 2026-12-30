// Last updated: 12/30/2026, 9:39:31 PM
1class Solution {
2    public int maximumUnits(int[][] boxTypes, int truckSize) {
3        Arrays.sort(boxTypes,(a,b)->Integer.compare(b[1],a[1]));
4        int units=0;
5        for(int [] box:boxTypes){
6            if(box[0]<=truckSize){
7                units+=box[0]*box[1];
8                truckSize-=box[0];
9            }
10            else{
11                units+=box[1]*truckSize;
12                break;
13            }
14        }
15        return units;
16    }
17}