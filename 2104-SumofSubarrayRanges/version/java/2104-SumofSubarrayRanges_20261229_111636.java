// Last updated: 12/29/2026, 11:16:36 AM
1class Solution {
2    public int [] findNge(int []arr){
3        int []next=new int[arr.length];
4        Stack <Integer> stk=new Stack<>();
5        for(int i=arr.length-1;i>=0;i--){
6            while(!stk.isEmpty()&&arr[stk.peek()]<=arr[i]){
7                stk.pop();
8            }
9            if(stk.isEmpty()){
10                next[i]=arr.length;
11            }
12            else{
13                next[i]=stk.peek();
14            }
15            stk.push(i);
16        }
17        return next;
18    }
19    public int[] findPge(int[] arr) {
20        int[] prev = new int[arr.length];
21        Stack<Integer> stk = new Stack<>();
22
23        for (int i = 0; i < arr.length; i++) {
24            while (!stk.isEmpty() &&
25                   arr[stk.peek()] < arr[i]) {
26                stk.pop();
27            }
28
29            prev[i] = stk.isEmpty() ? -1 : stk.peek();
30            stk.push(i);
31        }
32        return prev;
33    }
34
35    public int[] findNse(int[] arr) {
36        int[] next = new int[arr.length];
37        Stack<Integer> stk = new Stack<>();
38
39        for (int i = arr.length - 1; i >= 0; i--) {
40            while (!stk.isEmpty() &&
41                   arr[stk.peek()] >= arr[i]) {
42                stk.pop();
43            }
44
45            next[i] = stk.isEmpty() ? arr.length : stk.peek();
46            stk.push(i);
47        }
48        return next;
49    }
50
51    public int[] findPse(int[] arr) {
52        int[] prev = new int[arr.length];
53        Stack<Integer> stk = new Stack<>();
54
55        for (int i = 0; i < arr.length; i++) {
56            while (!stk.isEmpty() &&
57                   arr[stk.peek()] > arr[i]) {
58                stk.pop();
59            }
60
61            prev[i] = stk.isEmpty() ? -1 : stk.peek();
62            stk.push(i);
63        }
64        return prev;
65    }
66    public long subArrayRanges(int[] nums) {
67        int []nge=findNge(nums);
68        int []pge=findPge(nums);
69        int[] nse = findNse(nums);
70        int[] pse = findPse(nums);
71        long maxSum = 0;
72        long minSum = 0;
73
74        for (int i = 0; i < nums.length; i++) {
75
76            long leftMax = i - pge[i];
77            long rightMax = nge[i] - i;
78
79            maxSum += leftMax * rightMax * nums[i];
80
81            long leftMin = i - pse[i];
82            long rightMin = nse[i] - i;
83
84            minSum += leftMin * rightMin * nums[i];
85        }
86
87        return maxSum - minSum;
88    }
89}