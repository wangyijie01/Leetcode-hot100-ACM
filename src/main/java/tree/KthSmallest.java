package tree;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 230. 二叉搜索树中第 K 小的元素
 * 思路：容量为 k 的大根堆 + DFS 遍历，超过 k 就弹堆顶，遍历完堆顶即为第 k 小元素
 *
 * 输入：
 * 3,1,4,null,2
 * 1
 * 输出：1
 */
public class KthSmallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        int k = sc.nextInt();
        TreeNode root = TreeNode.buildTree(line.split("[,\\s]+"));
        System.out.println(kthSmallest(root, k));
        sc.close();
    }

    public static int kthSmallest(TreeNode root, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        dfs(root, k, pq);
        return pq.peek();
    }

    private static void dfs(TreeNode root, int k, PriorityQueue<Integer> pq) {
        if (root == null) {
            return;
        }
        dfs(root.left, k, pq);
        pq.add(root.val);
        while (!pq.isEmpty() && pq.size() > k) {
            pq.remove();
        }
        dfs(root.right, k, pq);
    }
}
