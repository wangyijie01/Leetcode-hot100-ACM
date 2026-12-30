package graph;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 208. 实现 Trie (前缀树)
 * 思路：前缀树，每个节点维护 26 个小写字母子节点数组与单词结束标记 isEnd
 *
 * 输入：
 * 6
 * insert apple
 * search apple
 * search app
 * startsWith app
 * insert app
 * search app
 * 输出：
 * true
 * false
 * true
 * true
 */
public class Trie {
    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd;
    }

    private final TrieNode root;

    public Trie() {
        root = new TrieNode();
    }

    public void insert(String word) {
        TrieNode node = root;
        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            if (node.children[idx] == null) {
                node.children[idx] = new TrieNode();
            }
            node = node.children[idx];
        }
        node.isEnd = true;
    }

    public boolean search(String word) {
        TrieNode node = findNode(word);
        return node != null && node.isEnd;
    }

    public boolean startsWith(String prefix) {
        return findNode(prefix) != null;
    }

    private TrieNode findNode(String str) {
        TrieNode node = root;
        for (int i = 0; i < str.length(); i++) {
            int idx = str.charAt(i) - 'a';
            if (node.children[idx] == null) {
                return null;
            }
            node = node.children[idx];
        }
        return node;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ops = sc.nextInt();
        Trie trie = new Trie();
        for (int i = 0; i < ops; i++) {
            String op = sc.next();
            String word = sc.next();
            if ("insert".equals(op)) {
                trie.insert(word);
            } else if ("search".equals(op)) {
                System.out.println(trie.search(word));
            } else if ("startsWith".equals(op)) {
                System.out.println(trie.startsWith(word));
            }
        }
        sc.close();
    }
}
