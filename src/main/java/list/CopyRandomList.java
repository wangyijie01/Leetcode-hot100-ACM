package list;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 138. 随机链表的复制
 * 思路：原地交错链表法：先在每个节点后插入拷贝节点，再复制 random，最后拆分成两条链表，空间 O(1)
 *
 * 输入：
 * 5
 * 7 -1
 * 13 0
 * 11 4
 * 10 2
 * 1 0
 * (每行格式: val randomIndex, -1表示null)
 * 输出：[[7, null], [13, 0], [11, 4], [10, 2], [1, 0]]
 */
public class CopyRandomList {
    public static class Node {
        int val;
        Node next;
        Node random;

        public Node(int val) {
            this.val = val;
        }

        public Node(int val, Node next) {
            this.val = val;
            this.next = next;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Node[] nodes = new Node[n];
        int[] randomIdx = new int[n];
        for (int i = 0; i < n; i++) {
            nodes[i] = new Node(sc.nextInt());
            randomIdx[i] = sc.nextInt();
            if (i > 0) {
                nodes[i - 1].next = nodes[i];
            }
        }
        for (int i = 0; i < n; i++) {
            if (randomIdx[i] >= 0 && randomIdx[i] < n) {
                nodes[i].random = nodes[randomIdx[i]];
            }
        }
        Node copied = copyRandomList(n == 0 ? null : nodes[0]);
        Map<Node, Integer> indexMap = new HashMap<>();
        int idx = 0;
        for (Node cur = copied; cur != null; cur = cur.next) {
            indexMap.put(cur, idx++);
        }
        List<String> out = new ArrayList<>();
        for (Node cur = copied; cur != null; cur = cur.next) {
            String r = cur.random == null ? "null" : String.valueOf(indexMap.get(cur.random));
            out.add("[" + cur.val + ", " + r + "]");
        }
        System.out.println(out);
        sc.close();
    }

    public static Node copyRandomList(Node head) {
        // 1. 复制每个节点，把新节点直接插到原节点的后面
        for (Node cur = head; cur != null; cur = cur.next.next) {
            cur.next = new Node(cur.val, cur.next);
        }

        // 2. 遍历交错链表中的原链表节点，复制 random 指针
        for (Node cur = head; cur != null; cur = cur.next.next) {
            if (cur.random != null) {
                cur.next.random = cur.random.next;
            }
        }

        // 3. 把交错链表分离成两个链表
        Node dummy = new Node(0);
        Node tail = dummy;
        for (Node cur = head; cur != null; cur = cur.next, tail = tail.next) {
            Node copy = cur.next;
            tail.next = copy;           // 把新节点插在 tail 的后面
            cur.next = cur.next.next;   // 恢复原节点的 next
        }
        return dummy.next;
    }
}
