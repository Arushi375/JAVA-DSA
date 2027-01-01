// Last updated: 1/1/2027, 6:20:01 PM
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
11            if(nums[mid]==nums[low]&&nums[high]==nums[mid]){
12                high--;
13                low++;
14            }
15            else if(nums[mid]>nums[high]){
16                low=mid+1;
17            }
18            else{
19                high=mid-1;
20            }
21        }
22        return min;
23    }
24}