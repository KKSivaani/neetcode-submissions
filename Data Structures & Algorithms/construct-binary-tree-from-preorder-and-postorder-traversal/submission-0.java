class Solution {
    int preInd;
    Map<Integer, Integer> map;

    private TreeNode build(int[] preorder, int left, int right) {
        if (left > right) {
            return null;
        }
        TreeNode root = new TreeNode(preorder[preInd]);
        preInd++;
        if (left == right) {
            return root;
        }
        int postInd = map.get(preorder[preInd]);
        root.left = build(preorder, left, postInd);
        root.right = build(preorder, postInd + 1, right - 1);
        return root;
    }

    public TreeNode constructFromPrePost(int[] preorder, int[] postorder) {
        preInd = 0;
        map = new HashMap<>();
        int n = postorder.length;
        for (int i = 0; i < n; i++) {
            map.put(postorder[i], i);
        }
        return build(preorder, 0, n - 1);
    }
}