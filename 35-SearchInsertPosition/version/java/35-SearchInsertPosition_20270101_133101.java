// Last updated: 1/1/2027, 1:31:01 PM
1class Solution {
2    public int searchInsert(int[] nums, int target) {
3        //lower bound (arr[index]>=target)
4        int low=0;
5        int high=nums.length;
6        while(low<high){
7            int mid=low+(high-low)/2;
8            if(nums[mid]>=target){
9                high=mid;
10            }
11            else{
12                low=mid+1;
13            }
14        }
15        return low;
16        
17    }
18}