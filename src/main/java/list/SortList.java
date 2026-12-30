package list;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 148. 排序链表
 * 思路：链表归并排序：快慢指针找中点并断链，左右分别递归排序后再合并
 *
 * 输入：4,2,1,3
 * 输出：[1, 2, 3, 4]
 */
public class SortList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        ListNode head = line.isEmpty() ? null : ListNode.buildList(line.split("[,\\s]+"));
        ListNode res = sortList(head);
        List<Integer> out = new ArrayList<>();
        while (res != null) {
            out.add(res.val);
            res = res.next;
        }
        System.out.println(out);
        sc.close();
    }

    public static ListNode sortList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        // 找到中间节点 head2，并断开 head2 与其前一个节点的连接
        ListNode head2 = middleNode(head);
        // 分治
        head = sortList(head);
        head2 = sortList(head2);
        // 合并
        return mergeTwoLists(head, head2);
    }

    private static ListNode middleNode(ListNode head) {
        ListNode pre = head;
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            pre = slow; // 记录 slow 的前一个节点
            fast = fast.next.next;
            slow = slow.next;
        }
        pre.next = null; // 断开 slow 的前一个节点和 slow 的连接
        return slow;
    }

    private static ListNode mergeTwoLists(ListNode head, ListNode head2) {
        if (head == null) {
            return head2;
        }
        if (head2 == null) {
            return head;
        }
        if (head.val < head2.val) {
            head.next = mergeTwoLists(head.next, head2);
            return head;
        } else {
            head2.next = mergeTwoLists(head, head2.next);
            return head2;
        }
    }
}
