// Last updated: 1/1/2027, 3:44:39 PM
1class Solution {
2    public int mySqrt(int x) {
3      int mid=0,high=x/2,low=0;
4      int ans=0;
5      if (x==0||x==1){return x;}
6      while(low<=high) {
7        mid=low+(high-low)/2;
8        long square=(long) mid*mid;
9        if(square==x){
10            return mid;
11        }
12        else if( square < x){
13            ans=mid;
14            low=mid+1;
15        }
16        else{
17            high=mid-1;
18        }
19      }
20       return ans;
21    }
22}