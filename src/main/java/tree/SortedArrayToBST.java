package tree;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 108. 将有序数组转换为二叉搜索树
 * 思路：左闭右开区间 [start, end) 递归取中点建根，左右半区分别构建平衡左右子树
 *
 * 输入：-10,-3,0,5,9
 * 输出：[0, -3, 9, -10, null, 5]
 */
public class SortedArrayToBST {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        String[] parts = line.split("[,\\s]+");
        int[] nums = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            nums[i] = Integer.parseInt(parts[i]);
        }
        TreeNode root = sortedArrayToBST(nums);
        System.out.println(levelOrderList(root));
        sc.close();
    }

    public static TreeNode sortedArrayToBST(int[] nums) {
        return dfs(nums, 0, nums.length);
    }

    private static TreeNode dfs(int[] nums, int start, int end) {
        if (start >= end) {
            return null;
        }
        int index = (start + end) >> 1;
        TreeNode node = new TreeNode(nums[index]);
        node.left = dfs(nums, start, index);
        node.right = dfs(nums, index + 1, end);
        return node;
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
