package list;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 142. 环形链表 II
 * 思路：快慢指针判环，相遇后另起指针从 head 与 slow 同步前移，再次相遇即为入环点
 *
 * 输入：
 * 3,2,0,-4
 * 1   (环入口下标，-1表示无环)
 * 输出：2 (入环节点的值，无环输出 null)
 */
public class DetectCycle {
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
        ListNode entry = detectCycle(head);
        System.out.println(entry == null ? "null" : entry.val);
        sc.close();
    }

    public static ListNode detectCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                ListNode ptr = head;
                while (ptr != slow) {
                    ptr = ptr.next;
                    slow = slow.next;
                }
                return ptr;
            }
        }
        return null;
    }
}
