package tree;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 105. 从前序与中序遍历序列构造二叉树
 * 思路：HashMap 缓存中序下标，采用左闭右开区间递归划分左右子树构造二叉树
 *
 * 输入：
 * 3,9,20,15,7
 * 9,3,15,20,7
 * 输出：[3, 9, 20, null, null, 15, 7]
 */
public class BuildTree {
    private static Map<Integer, Integer> map;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] preParts = sc.nextLine().trim().split("[,\\s]+");
        String[] inParts = sc.nextLine().trim().split("[,\\s]+");
        int[] preorder = new int[preParts.length];
        int[] inorder = new int[inParts.length];
        for (int i = 0; i < preParts.length; i++) {
            preorder[i] = Integer.parseInt(preParts[i]);
            inorder[i] = Integer.parseInt(inParts[i]);
        }
        TreeNode root = buildTree(preorder, inorder);
        System.out.println(levelOrderList(root));
        sc.close();
    }

    public static TreeNode buildTree(int[] preorder, int[] inorder) {
        map = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }
        return findNode(inorder, 0, inorder.length, preorder, 0, preorder.length);
    }

    private static TreeNode findNode(int[] inorder, int inBegin, int inEnd,
                                     int[] preorder, int preBegin, int preEnd) {
        if (inBegin >= inEnd || preBegin >= preEnd) {
            return null;
        }
        int rootIndex = map.get(preorder[preBegin]);
        TreeNode root = new TreeNode(inorder[rootIndex]);
        int lenOfLeft = rootIndex - inBegin;
        root.left = findNode(inorder, inBegin, rootIndex, preorder, preBegin + 1, preBegin + 1 + lenOfLeft);
        root.right = findNode(inorder, rootIndex + 1, inEnd, preorder, preBegin + 1 + lenOfLeft, preEnd);
        return root;
    }

    private static List<String> levelOrderList(TreeNode root) {
        List<String> res = new ArrayList<>();
        if (root == null) {
            return res;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            TreeNode cur = queue.poll();
            if (cur == null) {
                res.add("null");
            } else {
                res.add(String.valueOf(cur.val));
                queue.offer(cur.left);
                queue.offer(cur.right);
            }
        }
        while (!res.isEmpty() && res.get(res.size() - 1).equals("null")) {
            res.remove(res.size() - 1);
        }
        return res;
    }
}
