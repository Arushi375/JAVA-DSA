// Last updated: 1/2/2027, 12:43:20 AM
1class Solution {
2    public int maxScore(int[] cardPoints, int k) {
3        int left=0;
4        int right=0;
5        int l=0;
6        int r=cardPoints.length-1;
7        int maxSum=0;
8        while(l<k){
9            left+=cardPoints[l++];
10        }
11        maxSum=left;
12        l=k-1;
13        while(l>-1&&r>-1){
14            left-=cardPoints[l--];
15            right+=cardPoints[r--];
16            maxSum=Math.max(maxSum,left+right);
17        }
18        return maxSum;
19
20    }
21}