package list;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 21. 合并两个有序链表
 * 思路：递归合并两个有序链表，较小头节点的 next 指向剩余部分的合并结果
 *
 * 输入：
 * 1,2,4
 * 1,3,4
 * 输出：[1, 1, 2, 3, 4, 4]
 */
public class MergeTwoLists {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String l1 = sc.hasNextLine() ? sc.nextLine().trim() : "";
        String l2 = sc.hasNextLine() ? sc.nextLine().trim() : "";
        ListNode list1 = l1.isEmpty() ? null : ListNode.buildList(l1.split("[,\\s]+"));
        ListNode list2 = l2.isEmpty() ? null : ListNode.buildList(l2.split("[,\\s]+"));
        ListNode merged = mergeTwoLists(list1, list2);
        List<Integer> out = new ArrayList<>();
        while (merged != null) {
            out.add(merged.val);
            merged = merged.next;
        }
        System.out.println(out);
        sc.close();
    }

    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if (list1 == null) {
            return list2;
        }
        if (list2 == null) {
            return list1;
        }
        if (list1.val < list2.val) {
            list1.next = mergeTwoLists(list1.next, list2);
            return list1;
        } else {
            list2.next = mergeTwoLists(list1, list2.next);
            return list2;
        }
    }
}
