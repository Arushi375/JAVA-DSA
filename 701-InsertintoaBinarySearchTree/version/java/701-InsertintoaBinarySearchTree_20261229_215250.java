// Last updated: 12/29/2026, 9:52:50 PM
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
17    public TreeNode insertIntoBST(TreeNode root, int val) {
18        if(root==null){
19            return new TreeNode(val);
20        }
21        TreeNode temp=root;
22        while(true){
23            if(val>temp.val){
24                if(temp.right!=null){
25                temp=temp.right;}
26                else{
27                    temp.right=new TreeNode(val);
28                    break;
29                }
30            }
31            else{
32                if(temp.left!=null){
33                temp=temp.left;}
34                else{
35                    temp.left=new TreeNode(val);
36                    break;
37                }
38            }
39        }
40        
41        return root;
42    }
43}