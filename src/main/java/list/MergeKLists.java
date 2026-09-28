package list;

/**
 * 23. 合并k个升序链表
 */
public class MergeKLists {
    public static ListNode mergeKLists(ListNode[] lists){
        ListNode head = null;
        for(ListNode node : lists){
            head = mergeTwoList(head, node);
        }
        return head;
    }
    public static ListNode mergeTwoList(ListNode head1, ListNode head2){
        if(head1 == null){
            return head2;
        }
        if(head2 == null){
            return head1;
        }
        if(head1.val < head2.val){
            head1.next = mergeTwoList(head1.next, head2);
            return head1;
        }
        head2.next = mergeTwoList(head2.next, head1);
        return head2;

    }


}
