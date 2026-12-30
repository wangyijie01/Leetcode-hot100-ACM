package greedy;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 763. 划分字母区间
 * 思路：先统计每个字母最后出现位置，遍历时不断扩充当前区间右端点 end，i == end 时切分
 *
 * 输入：ababcbacadefegdehijhklij
 * 输出：[9, 7, 8]
 */
public class PartitionLabels {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine().trim();
        System.out.println(partitionLabels(s));
        sc.close();
    }

    public static List<Integer> partitionLabels(String s) {
        int[] lastPos = new int[26];
        for (int i = 0; i < s.length(); i++) {
            lastPos[s.charAt(i) - 'a'] = i;
        }
        List<Integer> res = new ArrayList<>();
        int start = 0, end = 0;
        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, lastPos[s.charAt(i) - 'a']);
            if (i == end) {
                res.add(end - start + 1);
                start = i + 1;
            }
        }
        return res;
    }
}
