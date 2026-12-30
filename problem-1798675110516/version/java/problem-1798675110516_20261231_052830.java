// Last updated: 12/31/2026, 5:28:30 AM
1class Solution {
2    public int jump(int[] nums) {
3        int nJumps=0;
4        int currEnd=0;
5        int farthest=0;
6        if(nums.length<=1){
7            return 0;
8        }
9        for(int i=0;i<nums.length;i++){
10            farthest=Math.max(farthest,i+nums[i]);
11            if(i==currEnd){
12                currEnd=farthest;
13                nJumps++;
14                if(currEnd>=nums.length-1){
15                    break;
16                }
17            }
18        }
19        return nJumps;
20    }
21}