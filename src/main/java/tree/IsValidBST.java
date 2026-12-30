package tree;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 98. 验证二叉搜索树
 * 思路：利用 BST 中序遍历严格递增的性质，递归过程中用 pre 记录前驱节点值校验
 *
 * 输入：2,1,3
 * 输出：true
 */
public class IsValidBST {
    private static long pre;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        TreeNode root = line.isEmpty() ? null : TreeNode.buildTree(line.split("[,\\s]+"));
        System.out.println(isValidBST(root));
        sc.close();
    }

    public static boolean isValidBST(TreeNode root) {
        pre = Long.MIN_VALUE;
        return inorderCheck(root);
    }

    private static boolean inorderCheck(TreeNode root) {
        if (root == null) {
            return true;
        }
        if (!inorderCheck(root.left)) { // 左
            return false;
        }
        if (root.val <= pre) { // 中
            return false;
        }
        pre = root.val;
        return inorderCheck(root.right); // 右
    }
}
