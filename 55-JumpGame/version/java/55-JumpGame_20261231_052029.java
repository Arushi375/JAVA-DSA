// Last updated: 12/31/2026, 5:20:29 AM
1class Solution {
2    public boolean canJump(int[] nums) {
3        int max=0;
4        int reach=0;
5        for(int i=0;i<nums.length;i++){
6            if(i>max){
7                return false;
8            }
9            reach=i+nums[i];
10            max=Math.max(reach,max);
11            if(max>=nums.length){
12                return true;
13            }
14            
15        }
16        return true;
17    }
18}