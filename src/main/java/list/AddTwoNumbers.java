package list;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 2. 两数相加
 * 思路：递归模拟竖式相加，每层计算当前位 s % 10 并将进位 s / 10 传给下一层
 *
 * 输入：
 * 2,4,3
 * 5,6,4
 * 输出：[7, 0, 8]
 */
public class AddTwoNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine().trim();
        String s2 = sc.nextLine().trim();
        ListNode l1 = ListNode.buildList(s1.split("[,\\s]+"));
        ListNode l2 = ListNode.buildList(s2.split("[,\\s]+"));
        ListNode sum = addTwoNumbers(l1, l2);
        List<Integer> out = new ArrayList<>();
        while (sum != null) {
            out.add(sum.val);
            sum = sum.next;
        }
        System.out.println(out);
        sc.close();
    }

    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        return addTwo(l1, l2, 0);
    }

    private static ListNode addTwo(ListNode l1, ListNode l2, int carry) {
        if (l1 == null && l2 == null && carry == 0) {
            return null;
        }
        int s = carry;
        if (l1 != null) {
            s += l1.val;
            l1 = l1.next;
        }
        if (l2 != null) {
            s += l2.val;
            l2 = l2.next;
        }
        ListNode node = new ListNode(s % 10); // 余数为当前节点值
        node.next = addTwo(l1, l2, s / 10);   // 商为进位
        return node;
    }
}
