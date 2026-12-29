// Last updated: 12/29/2026, 10:21:31 PM
1
2class Solution {
3
4    public TreeNode inorderSuccessor(TreeNode root) {
5        root = root.right;
6
7        while (root.left != null) {
8            root = root.left;
9        }
10
11        return root;
12    }
13
14    public TreeNode deleteNode(TreeNode root, int key) {
15
16        if (root == null) {
17            return null;
18        }
19
20        if (key < root.val) {
21            root.left = deleteNode(root.left, key);
22        }
23        else if (key > root.val) {
24            root.right = deleteNode(root.right, key);
25        }
26        else {
27
28            // Case 1: No left child
29            if (root.left == null) {
30                return root.right;
31            }
32
33            // Case 2: No right child
34            if (root.right == null) {
35                return root.left;
36            }
37
38            // Case 3: Two children
39            TreeNode successor = inorderSuccessor(root);
40
41            root.val = successor.val;
42
43            root.right = deleteNode(root.right, successor.val);
44        }
45
46        return root;
47    }
48}
49