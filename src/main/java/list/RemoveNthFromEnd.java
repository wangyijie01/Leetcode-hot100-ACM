package list;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 19. 删除链表的倒数第 N 个结点
 * 思路：哨兵节点 dummy + 双指针，right 先走 n 步，再与 left 同步走到末尾删掉 left.next
 *
 * 输入：
 * 1,2,3,4,5
 * 2
 * 输出：[1, 2, 3, 5]
 */
public class RemoveNthFromEnd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        int n = sc.nextInt();
        ListNode head = line.isEmpty() ? null : ListNode.buildList(line.split("[,\\s]+"));
        ListNode res = removeNthFromEnd(head, n);
        List<Integer> out = new ArrayList<>();
        while (res != null) {
            out.add(res.val);
            res = res.next;
        }
        System.out.println(out);
        sc.close();
    }

    public static ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode left = dummy;
        ListNode right = dummy;

        while (n > 0) {
            right = right.next; // 右指针先向右走 n 步
            n--;
        }
        while (right.next != null) { // 左右指针一起走
            left = left.next;
            right = right.next;
        }
        left.next = left.next.next;
        return dummy.next;
    }
}
