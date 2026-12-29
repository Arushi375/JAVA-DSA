// Last updated: 12/29/2026, 10:30:46 PM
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
17    public void inOrder(TreeNode root,ArrayList arr){
18        if(root==null){
19            return ;
20        }
21        inOrder(root.left,arr);
22        arr.add(root.val);
23        inOrder(root.right,arr);
24    }
25    public int kthSmallest(TreeNode root, int k) {
26        ArrayList<Integer> list=new ArrayList<>();
27        inOrder(root,list);
28        return list.get(k-1);
29
30    }
31}