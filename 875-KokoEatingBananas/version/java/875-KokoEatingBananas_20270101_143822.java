// Last updated: 1/1/2027, 2:38:22 PM
1class Solution {
2    private long calculateTotalSpeed(int[] piles, int speed){
3    long totalTime = 0;
4
5    for(int bananas : piles){
6        totalTime += (long)Math.ceil((double)bananas / speed);
7    }
8
9    return totalTime;
10}
11    public int minEatingSpeed(int[] piles, int h) {
12        int low=1;
13        int high =0;
14        
15        for(int i=0;i<piles.length;i++){
16            if(piles[i]>high){high=piles[i];}
17        }
18        int ans=high;
19        int mid=0;
20        while(low<=high){
21            mid=(low+high)/2;
22            long k=calculateTotalSpeed(piles,mid);
23            if(k<=h){
24                ans=mid;
25                high=mid-1;
26            }
27            else{
28                low=mid+1;
29            }
30
31        }
32        return ans;
33    }
34}