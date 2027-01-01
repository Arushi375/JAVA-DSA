// Last updated: 1/1/2027, 6:57:08 PM
1class Solution {
2    public boolean searchMatrix(int[][] matrix, int target) {
3        int low=0;
4        int n=matrix.length;
5        int m=matrix[0].length;
6        int high=m*n-1;
7        int k=target;
8        while(low<=high){
9            int mid=(high+low)/2;
10            int row=mid/m;
11            int col=mid%m;
12            if(matrix[row][col]==k){
13                return true;
14            }
15            else if(matrix[row][col]<k){
16                low=mid+1;
17            }
18            else{
19                high=mid-1;
20            }
21        }
22        return false;
23    }
24}