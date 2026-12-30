package list;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 24. 两两交换链表中的节点
 * 思路：哨兵节点 dummy + 四指针 node0~node3 迭代两两交换相邻节点
 *
 * 输入：1,2,3,4
 * 输出：[2, 1, 4, 3]
 */
public class SwapPairs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        ListNode head = line.isEmpty() ? null : ListNode.buildList(line.split("[,\\s]+"));
        ListNode res = swapPairs(head);
        List<Integer> out = new ArrayList<>();
        while (res != null) {
            out.add(res.val);
            res = res.next;
        }
        System.out.println(out);
        sc.close();
    }

    public static ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode node0 = dummy;
        ListNode node1 = head;

        while (node1 != null && node1.next != null) {
            ListNode node2 = node1.next;
            ListNode node3 = node2.next;

            node0.next = node2; // 0 -> 2
            node2.next = node1; // 2 -> 1
            node1.next = node3; // 1 -> 3

            node0 = node1; // 下一轮交换，0 是 1
            node1 = node3; // 下一轮交换，1 是 3
        }
        return dummy.next;
    }
}
