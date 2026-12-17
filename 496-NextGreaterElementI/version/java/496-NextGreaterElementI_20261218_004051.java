// Last updated: 12/18/2026, 12:40:51 AM
1class Solution {
2    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
3        int []next=new int [nums2.length];
4        int []ans=new int [nums1.length];
5        Stack <Integer> stk=new Stack<>();
6        for(int i=nums2.length-1;i>=0;i--){
7            while(!stk.isEmpty()&&stk.peek()<=nums2[i]){
8                stk.pop();
9            }
10            if(stk.isEmpty()){
11                next[i]=-1;
12            }
13            else{
14                next[i]=stk.peek();
15            }
16            stk.push(nums2[i]);
17        }
18        for(int i = 0; i < nums1.length; i++) {
19            for(int j = 0; j < nums2.length; j++) {
20                if(nums1[i] == nums2[j]) {
21                    ans[i] = next[j];
22                    break;
23                }
24            }
25        }
26
27        return ans;
28       
29    }
30}