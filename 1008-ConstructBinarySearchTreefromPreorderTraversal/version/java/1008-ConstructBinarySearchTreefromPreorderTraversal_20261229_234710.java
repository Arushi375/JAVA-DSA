// Last updated: 12/29/2026, 11:47:10 PM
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
17    public TreeNode bstFromPreorder(int[] preorder) {
18        return build(preorder,Integer.MAX_VALUE,new int []{0});
19    }
20    public TreeNode build(int []arr,int bound,int[] i){
21        if(i[0]==arr.length||arr[i[0]]>bound){return null;}
22        TreeNode root=new TreeNode(arr[i[0]++]);
23        root.left=build(arr,root.val,i);
24        root.right=build(arr,bound,i);
25        return root;
26    }
27
28}