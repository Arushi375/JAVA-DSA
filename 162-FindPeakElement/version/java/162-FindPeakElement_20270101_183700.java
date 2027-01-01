// Last updated: 1/1/2027, 6:37:00 PM
1class Solution {
2    public int findPeakElement(int[] nums) {
3        int n=nums.length;
4        if(nums.length==1){return 0;}
5        if (nums[0] > nums[1]) return 0;
6        if (nums[n - 1] > nums[n - 2]) return n - 1;
7        int left=1;
8        int right=nums.length-2;
9        int mid=0;
10        while(left<=right){
11            mid=left+(right-left)/2;
12            if(nums[mid-1]<nums[mid]&&nums[mid+1]<nums[mid]){
13                return mid;
14            }
15            else if(nums[mid+1]>nums[mid]){
16                left=mid+1;
17            }
18            else{
19                right=mid-1;
20            }
21        }
22        return -1;
23    }
24}