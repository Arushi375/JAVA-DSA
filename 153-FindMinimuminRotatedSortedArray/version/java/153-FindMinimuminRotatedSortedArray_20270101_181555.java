// Last updated: 1/1/2027, 6:15:55 PM
1class Solution {
2    public int findMin(int[] nums) {
3        int low=0;
4        int high=nums.length-1;
5        int min=Integer.MAX_VALUE;
6        while(low<=high){
7            int mid=low+(high-low)/2;
8            if(nums[mid]<min){
9                min=nums[mid];
10            }
11            else if(nums[mid]>nums[high]){
12                low=mid+1;
13            }
14            else{
15                high=mid-1;
16            }
17        }
18        return min;
19    }
20}