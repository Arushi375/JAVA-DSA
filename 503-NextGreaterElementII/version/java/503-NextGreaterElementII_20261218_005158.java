// Last updated: 12/18/2026, 12:51:58 AM
1class Solution {
2    public int[] nextGreaterElements(int[] nums) {
3        int []ans=new int[nums.length];
4        Stack <Integer> stk=new Stack<>();
5        for(int i=2*nums.length-1;i>=0;i--){
6            int idx=i%nums.length;
7            while(!stk.isEmpty()&&stk.peek()<=nums[idx]){
8                stk.pop();
9            }
10            ans[idx]=(stk.isEmpty())?-1:stk.peek();
11            stk.push(nums[idx]);
12        }
13        return ans;
14    }
15}