package tree;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 199. 二叉树的右视图
 * 思路：先右后左 DFS，当 depth == res.size() 时说明该层第一次访问到，即为最右侧节点
 *
 * 输入：1,2,3,null,5,null,4
 * 输出：[1, 3, 4]
 */
public class RightSideView {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        TreeNode root = line.isEmpty() ? null : TreeNode.buildTree(line.split("[,\\s]+"));
        System.out.println(rightSideView(root));
        sc.close();
    }

    public static List<Integer> rightSideView(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        dfs(root, 0, res);
        return res;
    }

    private static void dfs(TreeNode root, int depth, List<Integer> res) {
        if (root == null) {
            return;
        }
        if (depth == res.size()) { // 这个深度首次遇到
            res.add(root.val);
        }
        dfs(root.right, depth + 1, res); // 先递归右子树，保证首次遇到的一定是最右边的节点
        dfs(root.left, depth + 1, res);
    }
}
