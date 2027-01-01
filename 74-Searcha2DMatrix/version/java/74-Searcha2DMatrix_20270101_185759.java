// Last updated: 1/1/2027, 6:57:59 PM
1class Solution {
2    public boolean searchMatrix(int[][] matrix, int target) {
3      int m=matrix.length;
4      int n=matrix[0].length;
5      int low=0;
6      int high=m*n-1;
7      while(low<=high){
8        int mid=low+(high-low)/2;
9        int row=mid/n;
10        int col=mid%n;
11        if(matrix[row][col]==target){
12            return true;
13        }
14        else if(matrix[row][col]>target){
15            high=mid-1;
16        }
17        else{
18            low=mid+1;
19        }
20      }
21      return false;
22    }
23}