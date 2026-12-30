package list;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 141. 环形链表
 * 思路：快慢指针（Floyd 判圈），快指针每次走两步、慢指针走一步，相遇说明有环
 *
 * 输入：
 * 3,2,0,-4
 * 1   (环入口下标，-1表示无环)
 * 输出：true
 */
public class HasCycle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        int pos = sc.nextInt();
        ListNode head = null;
        if (!line.isEmpty()) {
            String[] parts = line.split("[,\\s]+");
            ListNode[] nodes = new ListNode[parts.length];
            for (int i = 0; i < parts.length; i++) {
                nodes[i] = new ListNode(Integer.parseInt(parts[i]));
                if (i > 0) {
                    nodes[i - 1].next = nodes[i];
                }
            }
            if (pos >= 0 && pos < nodes.length) {
                nodes[nodes.length - 1].next = nodes[pos];
            }
            head = nodes[0];
        }
        System.out.println(hasCycle(head));
        sc.close();
    }

    public static boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }
}
