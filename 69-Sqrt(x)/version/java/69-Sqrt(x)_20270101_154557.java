// Last updated: 1/1/2027, 3:45:57 PM
1class Solution {
2    public int mySqrt(int x) {
3        if(x==0||x==1){
4            return x;
5        }
6        int low=1;
7        int high=x/2;
8        int ans=0;
9        while(low<=high){
10            int mid=low+(high-low)/2;
11            long square=(long) mid*mid;
12            if(square==x){
13                return mid;
14            }
15            else if(square>x){
16                high=mid-1;
17            }
18            else{
19                ans=mid;
20                low=mid+1;
21            }
22        }
23        return ans;
24    }
25}