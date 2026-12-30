package tree;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 104. 二叉树的最大深度
 * 思路：后序递归求左右子树最大深度，取较大值加 1 返回
 *
 * 输入：3,9,20,null,null,15,7
 * 输出：3
 */
public class MaxDepth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        TreeNode root = line.isEmpty() ? null : TreeNode.buildTree(line.split("[,\\s]+"));
        System.out.println(maxDepth(root));
        sc.close();
    }

    public static int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return Math.max(maxDepth(root.left), maxDepth(root.right)) + 1;
    }
}
