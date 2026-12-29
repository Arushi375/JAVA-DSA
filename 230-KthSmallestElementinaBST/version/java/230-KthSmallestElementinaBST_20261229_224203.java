// Last updated: 12/29/2026, 10:42:03 PM
1/**
2 * Definition for a binary tree node.
3 * public class TreeNode {
4 *     int val;
5 *     TreeNode left;
6 *     TreeNode right;
7 *     TreeNode() {}
8 *     TreeNode(int val) { this.val = val; }
9 *     TreeNode(int val, TreeNode left, TreeNode right) {
10 *         this.val = val;
11 *         this.left = left;
12 *         this.right = right;
13 *     }
14 * }
15 */
16class Solution {
17    int count=0;
18    int ans=0;
19    public int kthSmallest(TreeNode root, int k) {
20        if(root==null){return ans;}
21        kthSmallest(root.left,k);
22        if(++count==k){
23            ans= root.val;
24        }
25        kthSmallest(root.right,k);
26        return ans;
27    }
28}