package tree;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 114. 二叉树展开为链表
 * 思路：右 -> 左 -> 根 逆先序递归，配合头插法维护链表头 head，原地展开为单链表
 *
 * 输入：1,2,5,3,4,null,6
 * 输出：[1, 2, 3, 4, 5, 6]
 */
public class Flatten {
    private static TreeNode head;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        TreeNode root = line.isEmpty() ? null : TreeNode.buildTree(line.split("[,\\s]+"));
        flatten(root);
        List<Integer> out = new ArrayList<>();
        TreeNode cur = root;
        while (cur != null) {
            out.add(cur.val);
            cur = cur.right;
        }
        System.out.println(out);
        sc.close();
    }

    public static void flatten(TreeNode root) {
        head = null;
        dfs(root);
    }

    private static void dfs(TreeNode root) {
        if (root == null) {
            return;
        }
        dfs(root.right);
        dfs(root.left);
        root.left = null;
        root.right = head; // 头插法，相当于链表的 root.next = head
        head = root;       // 现在链表头节点是 root
    }
}
