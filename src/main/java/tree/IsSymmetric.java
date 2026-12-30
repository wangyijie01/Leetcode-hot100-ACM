package tree;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 101. 对称二叉树
 * 思路：同步递归比较两棵子树的外侧（左左 vs 右右）和内侧（左右 vs 右左）是否镜像相等
 *
 * 输入：1,2,2,3,4,4,3
 * 输出：true
 */
public class IsSymmetric {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        TreeNode root = line.isEmpty() ? null : TreeNode.buildTree(line.split("[,\\s]+"));
        System.out.println(isSymmetric(root));
        sc.close();
    }

    public static boolean isSymmetric(TreeNode root) {
        if (root == null) {
            return true;
        }
        return compare(root.left, root.right);
    }

    private static boolean compare(TreeNode left, TreeNode right) {
        if (left == null && right != null) {
            return false;
        }
        if (left != null && right == null) {
            return false;
        }
        if (left == null && right == null) {
            return true;
        }
        if (left.val != right.val) {
            return false;
        }
        // 比较外侧与内侧
        boolean compareOutside = compare(left.left, right.right);
        boolean compareInside = compare(left.right, right.left);
        return compareOutside && compareInside;
    }
}
