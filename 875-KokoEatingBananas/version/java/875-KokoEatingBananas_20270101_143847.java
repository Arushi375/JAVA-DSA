// Last updated: 1/1/2027, 2:38:47 PM
1class Solution {
2    private long totalHours(int []piles,int speed){
3        long total=0;
4        for(int i:piles){
5            total+=(int)(Math.ceil((double)i/speed));
6        }
7        return total;
8    }
9    public int minEatingSpeed(int[] piles, int h) {
10        
11        int low=1;
12        int high=0;
13        for(int bananas:piles){
14            high=Math.max(high,bananas);
15        }
16        int ans=high;
17        while(low<=high){
18            int mid=low+(high-low)/2;
19            long k=totalHours(piles,mid);
20            if(k<=h){
21                high=mid-1;
22                ans=mid;
23            }
24            else{
25                low=mid+1;
26            }
27        }
28        return ans;
29        
30
31    }
32}