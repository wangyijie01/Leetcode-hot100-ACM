package list;

public class ListNode {
    int val;
    ListNode next;
    public ListNode(int v){
        val = v;
        next = null;
    }
    public static ListNode buildList(String[] str){
        if(str == null || str.length == 0){
            return null;
        }
        ListNode dummy = new ListNode(-1); //虚拟头节点
        ListNode cur = dummy;
        for(String s : str){
            cur.next = new ListNode(Integer.parseInt(s));
            cur = cur.next;
        }
        return dummy.next;
    }


}
