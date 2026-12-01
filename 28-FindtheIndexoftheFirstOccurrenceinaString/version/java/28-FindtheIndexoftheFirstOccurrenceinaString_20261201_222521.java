// Last updated: 12/1/2026, 10:25:21 PM
1class Solution {
2    public int strStr(String haystack, String needle) {
3        int k=needle.length();
4        int left=0,right=k;
5        while(right<=haystack.length()){
6            if(haystack.substring(left,right).equals(needle)){
7                return left;
8            }
9            left++;
10            right++;
11        }
12        return -1;
13    }
14}