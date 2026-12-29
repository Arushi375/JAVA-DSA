// Last updated: 12/29/2026, 10:59:59 AM
1class Solution {
2    public int sumSubarrayMins(int[] arr) {
3        int []nse=findNse(arr);
4        int []pse=findPse(arr);
5        long total=0;
6        int mod=1000000007;
7        for(int i=0;i<arr.length;i++){
8            int left=i-pse[i];
9            int right=nse[i]-i;
10            total=(total + (long) left * right * arr[i]) % mod;
11        }
12        return (int)total;
13    }
14
15    public int [] findNse(int []arr){
16        int []next=new int[arr.length];
17        Stack <Integer> stk=new Stack<>();
18        for(int i=arr.length-1;i>=0;i--){
19            while(!stk.isEmpty()&&arr[stk.peek()]>=arr[i]){
20                stk.pop();
21            }
22            if(stk.isEmpty()){
23                next[i]=arr.length;
24            }
25            else{
26                next[i]=stk.peek();
27            }
28            stk.push(i);
29        }
30        return next;
31    }
32    public int [] findPse(int []arr){
33        int []prev=new int[arr.length];
34        Stack <Integer> stk=new Stack<>();
35        for(int i=0;i<arr.length;i++){
36            while(!stk.isEmpty()&&arr[stk.peek()]>arr[i]){
37                stk.pop();
38            }
39            if(stk.isEmpty()){
40                prev[i]=-1;
41            }
42            else{
43                prev[i]=stk.peek();
44            }
45            stk.push(i);
46        }
47        return prev;
48    }
49
50}