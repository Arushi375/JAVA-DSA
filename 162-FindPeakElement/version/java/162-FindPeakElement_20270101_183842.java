// Last updated: 1/1/2027, 6:38:42 PM
1class Solution {
2    public int findPeakElement(int[] nums) {
3        if(nums.length==1){
4            return 0;
5        }
6        if (nums[0] > nums[1]) return 0;
7        int n=nums.length;
8        if (nums[n - 1] > nums[n - 2]) return n - 1;
9        int low=1;
10        int high=nums.length-1;
11        while(low<=high){
12            int mid=low+(high-low)/2;
13            if(nums[mid-1]<nums[mid]&&nums[mid]>nums[mid]+1){
14                return mid;
15            }
16            else if(nums[mid+1]>nums[mid]){
17                low=mid+1;
18            }
19            else{
20                high=mid-1;
21            }
22        }
23        return low;
24    }
25}