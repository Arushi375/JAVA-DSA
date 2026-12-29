// Last updated: 12/29/2026, 10:38:35 PM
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
16
17class Solution {
18
19    public void solve(TreeNode root, int[] cnt, int[] ans, int k) {
20
21        if (root == null) {
22            return;
23        }
24
25        // Left
26        solve(root.left, cnt, ans, k);
27
28        // Root
29        cnt[0]++;
30
31        if (cnt[0] == k) {
32            ans[0] = root.val;
33            return;
34        }
35
36        // Right
37        solve(root.right, cnt, ans, k);
38    }
39
40    public int kthSmallest(TreeNode root, int k) {
41
42        int[] cnt = {0};
43        int[] ans = {-1};
44
45        solve(root, cnt, ans, k);
46
47        return ans[0];
48    }
49}
50