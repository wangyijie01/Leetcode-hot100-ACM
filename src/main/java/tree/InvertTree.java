package tree;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 226. 翻转二叉树
 * 思路：后序遍历先递归翻转左右子树，再交换当前节点的左右孩子
 *
 * 输入：4,2,7,1,3,6,9
 * 输出：[4, 7, 2, 9, 6, 3, 1]
 */
public class InvertTree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        TreeNode root = line.isEmpty() ? null : TreeNode.buildTree(line.split("[,\\s]+"));
        TreeNode inverted = invertTree(root);
        System.out.println(levelOrderList(inverted));
        sc.close();
    }

    public static TreeNode invertTree(TreeNode root) {
        if (root == null) {
            return null;
        }
        invertTree(root.left);
        invertTree(root.right);
        swapChildren(root);
        return root;
    }

    private static void swapChildren(TreeNode root) {
        TreeNode tmp = root.left;
        root.left = root.right;
        root.right = tmp;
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
