// Last updated: 12/18/2026, 12:21:00 AM
1class Solution {
2    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
3        int []ans=new int[nums1.length];
4        
5        for(int i=0;i<nums1.length;i++){
6            Stack<Integer> stk=new Stack<>();
7            int j=0;
8            while(j < nums2.length && nums2[j] != nums1[i]) {
9                j++;
10            }
11            for(int k = nums2.length - 1; k > j; k--) {
12    stk.push(nums2[k]);
13}
14            ans[i]=monotonicStack(nums2,nums1[i],stk);
15        }
16        return ans;
17    }
18    public int monotonicStack(int []arr,int num,Stack <Integer> stk){
19        while(!stk.isEmpty() && stk.peek()<=num){
20            stk.pop();
21        }
22        if(stk.isEmpty()){
23            return -1;
24        }
25        return stk.peek();
26    }
27}