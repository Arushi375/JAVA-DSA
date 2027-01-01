// Last updated: 1/2/2027, 2:33:00 AM
1class Solution {
2    public long maximumSubarraySum(int[] nums, int k) {
3
4        HashSet<Integer> set = new HashSet<>();
5
6        int left = 0;
7        long sum = 0;
8        long maxSum = 0;
9
10        for(int right = 0; right < nums.length; right++) {
11
12            // Remove duplicates
13            while(set.contains(nums[right])) {
14                sum -= nums[left];
15                set.remove(nums[left]);
16                left++;
17            }
18
19            // Add current element
20            set.add(nums[right]);
21            sum += nums[right];
22
23            // Maintain window size k
24            if(right - left + 1 > k) {
25                sum -= nums[left];
26                set.remove(nums[left]);
27                left++;
28            }
29
30            // Check valid window
31            if(right - left + 1 == k) {
32                maxSum = Math.max(maxSum, sum);
33            }
34        }
35
36        return maxSum;
37    }
38}