# Leetcode-hot100-ACM

个人刷题仓库，主要整理 **力扣 Hot 100**（17 个专题全部 100 题）以及部分 **CodeTop 高频面试题**，全部采用 **Java ACM 模式**（自带 `main` 方法与标准输入输出），方便本地 IDE 断点调试和应对笔试手撕。

> **个人原创飞书笔记**：
> [飞书算法笔记 - Hot 100 + CodeTop](https://rcnmy4pd0e4m.feishu.cn/wiki/TS6pwpz40i7eJEkhm0CcKTpOnGh?fromScene=spaceOverview)
> 笔记全部由本人逐题整理，包含详细图解、思路推导与 Java 集合速查；此外还整理了 Java 与 Agent 八股文以及高频面经，全部按类型系统归类，背起来非常顺畅。查看完整飞书笔记需小额付费，价格不高，有需要可以联系获取权限。

---

## 刷题建议与学习路线

1. **先核心代码模式，再转 ACM 模式**：一刷建议直接在力扣上先把解题思路、边界条件和复杂度吃透；二刷再集中切到本地用 ACM 模式自己建数据结构、写输入输出并配合断点调试（重点熟悉 `F8` 单步跳过、`F7` 进入方法、`F9` 跳到下一个断点）。
2. **分模块集中突破**：笔面试最高频的是 **动态规划、链表、二叉树、回溯、二分、单调栈、滑动窗口**，同类型题连着刷更容易沉淀固定模板（比如左闭右开 `[l, r)` 二分、哨兵节点 `dummy`、回溯三部曲）。
3. **重思路复用而非死记代码**：比如 33 题可以直接复用 153 题找旋转点，148 题链表排序可以拆成“找中点断链 + 21 题合并两个有序链表”，做题时把关联题串起来记忆效果最好。
4. **配套个人飞书专题笔记刷题更高效**：我在 [飞书算法笔记](https://rcnmy4pd0e4m.feishu.cn/wiki/TS6pwpz40i7eJEkhm0CcKTpOnGh?fromScene=spaceOverview) 中亲自按 **哈希、双指针、滑动窗口、动态规划、多维 DP、矩阵、回溯、二分查找、栈与队列、堆与优先队列、贪心、技巧、二叉树、图论、链表** 等专题分类整理了全部题目的详细图解、状态转移推导、易错边界与 Java STL 常用 API 速查。此外，知识库内还包含本人自行整理的 **Java 与 Agent 八股文** 以及 **高频面经**，同样全部按类型系统归纳，逻辑连贯，背起来非常顺畅。完整飞书笔记均为本人耗时整理，如果想看需要小额付费，价格不高；建议先结合笔记按专题理清思路，再来本仓库对照 ACM 模式代码动手敲一遍。

---

## ACM 模式常用写法与避坑

笔试 ACM 模式高频输入输出核心就四类：**数组（含二维矩阵）、字符串、链表、二叉树**，把下面几套模板练熟基本够用。

### 1. 一维数组 / 字符串读取

```java
Scanner sc = new Scanner(System.in);
String line = sc.nextLine().trim();
// 兼容逗号或空格分隔
String[] parts = line.split("[,\\s]+");
int[] nums = new int[parts.length];
for (int i = 0; i < parts.length; i++) {
    nums[i] = Integer.parseInt(parts[i]);
}
// 输出一维数组用 Arrays.toString(res)，二维数组用 Arrays.deepToString(res)
System.out.println(Arrays.toString(nums));
sc.close();
```

### 2. 二维矩阵读取

```java
Scanner sc = new Scanner(System.in);
int m = sc.nextInt();
int n = sc.nextInt();
int[][] matrix = new int[m][n];
for (int i = 0; i < m; i++) {
    for (int j = 0; j < n; j++) {
        matrix[i][j] = sc.nextInt();
    }
}
```

### 3. 链表构建（见 `list/ListNode.java`）

```java
public static ListNode buildList(String[] str) {
    if (str == null || str.length == 0) {
        return null;
    }
    ListNode dummy = new ListNode(-1); // 虚拟头节点简化边界判断
    ListNode cur = dummy;
    for (String s : str) {
        cur.next = new ListNode(Integer.parseInt(s));
        cur = cur.next;
    }
    return dummy.next;
}
```

### 4. 层序数组构建二叉树（见 `tree/TreeNode.java`）

```java
public static TreeNode buildTree(String[] nodes) {
    if (nodes == null || nodes.length == 0) {
        return null;
    }
    TreeNode root = new TreeNode(Integer.parseInt(nodes[0]));
    Queue<TreeNode> queue = new LinkedList<>();
    queue.offer(root);
    int index = 1;
    while (index < nodes.length && !queue.isEmpty()) {
        TreeNode cur = queue.poll();
        if (index < nodes.length && !nodes[index].equals("null")) {
            cur.left = new TreeNode(Integer.parseInt(nodes[index]));
            queue.offer(cur.left);
        }
        index++;
        if (index < nodes.length && !nodes[index].equals("null")) {
            cur.right = new TreeNode(Integer.parseInt(nodes[index]));
            queue.offer(cur.right);
        }
        index++;
    }
    return root;
}
```

### 5. 常见踩坑与 Java 容器建议

- **`nextInt()` 后紧跟 `nextLine()`**：`nextInt()` 不会吃掉行尾换行符，后面如果要读整行字符串，需要先补一次 `sc.nextLine()`；或者统一用 `nextLine()` 读进来再 `Integer.parseInt()`。
- **大数据量提速**：数据规模超过 $10^5$ 时，`Scanner` 容易超时，笔试建议换成 `BufferedReader` + `StringTokenizer` 搭配 `StringBuilder` 拼接输出。
- **常用容器选型**：
  - 栈 / 队列 / 双端队列优先用 `ArrayDeque`（比 `Stack` / `LinkedList` 更轻量高效）。
  - 计数统计善用 `map.put(k, map.getOrDefault(k, 0) + 1)`。
  - Top K 与动态中位数直接用 `PriorityQueue`（默认小顶堆，大顶堆传 `(a, b) -> b - a` 或 `Collections.reverseOrder()`，注意大整数相减溢出时改用 `Integer.compare(b, a)`）。
  - 频繁拼接字符串务必使用 `StringBuilder`。

---

## 本地编译与运行

环境要求：JDK 17+

```bash
# 编译全部源码
mkdir -p target/classes
javac -encoding UTF-8 -d target/classes $(find src/main/java -name '*.java')

# 运行示例（以 53. 最大子数组和 为例）
echo "-2,1,-3,4,-1,2,1,-5,4" | java -cp target/classes array.MaxSubArray
```

---

## 题目索引（Hot 100 全收录 + 高频拓展）

### 01. 哈希（3 题）

| 题号 | 题目 | 代码 |
| --- | --- | --- |
| 1 | 两数之和 | [Hash/TwoSum.java](src/main/java/Hash/TwoSum.java) |
| 49 | 字母异位词分组 | [Hash/GroupAnagrams.java](src/main/java/Hash/GroupAnagrams.java) |
| 128 | 最长连续序列 | [Hash/LongestConsecutive.java](src/main/java/Hash/LongestConsecutive.java) |

### 02. 双指针（4 题）

| 题号 | 题目 | 代码 |
| --- | --- | --- |
| 283 | 移动零 | [TwoPointers/MoveZeroes.java](src/main/java/TwoPointers/MoveZeroes.java) |
| 11 | 盛最多水的容器 | [TwoPointers/MaxArea.java](src/main/java/TwoPointers/MaxArea.java) |
| 15 | 三数之和 | [TwoPointers/ThreeSum.java](src/main/java/TwoPointers/ThreeSum.java) |
| 42 | 接雨水 | [TwoPointers/Trap.java](src/main/java/TwoPointers/Trap.java) |

### 03. 滑动窗口（2 题）

| 题号 | 题目 | 代码 |
| --- | --- | --- |
| 3 | 无重复字符的最长子串 | [slidingwindow/LengthOfLongestSubstring.java](src/main/java/slidingwindow/LengthOfLongestSubstring.java) |
| 438 | 找到字符串中所有字母异位词 | [slidingwindow/FindAnagrams.java](src/main/java/slidingwindow/FindAnagrams.java) |

### 04. 子串（3 题）

| 题号 | 题目 | 代码 |
| --- | --- | --- |
| 560 | 和为 K 的子数组 | [Hash/SubarraySum.java](src/main/java/Hash/SubarraySum.java) |
| 239 | 滑动窗口最大值 | [slidingwindow/MaxSlidingWindow.java](src/main/java/slidingwindow/MaxSlidingWindow.java) |
| 76 | 最小覆盖子串 | [slidingwindow/MinWindow.java](src/main/java/slidingwindow/MinWindow.java) |

### 05. 普通数组（5 题）

| 题号 | 题目 | 代码 |
| --- | --- | --- |
| 53 | 最大子数组和 | [array/MaxSubArray.java](src/main/java/array/MaxSubArray.java) |
| 56 | 合并区间 | [array/MergeIntervals.java](src/main/java/array/MergeIntervals.java) |
| 189 | 轮转数组 | [array/RotateArray.java](src/main/java/array/RotateArray.java) |
| 238 | 除自身以外数组的乘积 | [Hash/ProductExceptSelf.java](src/main/java/Hash/ProductExceptSelf.java) |
| 41 | 缺失的第一个正数 | [array/FirstMissingPositive.java](src/main/java/array/FirstMissingPositive.java) |

### 06. 矩阵（4 题）

| 题号 | 题目 | 代码 |
| --- | --- | --- |
| 73 | 矩阵置零 | [matrix/SetZeroes.java](src/main/java/matrix/SetZeroes.java) |
| 54 | 螺旋矩阵 | [matrix/SpiralOrder.java](src/main/java/matrix/SpiralOrder.java) |
| 48 | 旋转图像 | [matrix/RotateImage.java](src/main/java/matrix/RotateImage.java) |
| 240 | 搜索二维矩阵 II | [matrix/SearchMatrixII.java](src/main/java/matrix/SearchMatrixII.java) |

### 07. 链表（14 题）

| 题号 | 题目 | 代码 |
| --- | --- | --- |
| 160 | 相交链表 | [list/GetIntersectionNode.java](src/main/java/list/GetIntersectionNode.java) |
| 206 | 反转链表 | [list/ReverseList.java](src/main/java/list/ReverseList.java) |
| 234 | 回文链表 | [list/IsPalindrome.java](src/main/java/list/IsPalindrome.java) |
| 141 | 环形链表 | [list/HasCycle.java](src/main/java/list/HasCycle.java) |
| 142 | 环形链表 II | [list/DetectCycle.java](src/main/java/list/DetectCycle.java) |
| 21 | 合并两个有序链表 | [list/MergeTwoLists.java](src/main/java/list/MergeTwoLists.java) |
| 2 | 两数相加 | [list/AddTwoNumbers.java](src/main/java/list/AddTwoNumbers.java) |
| 19 | 删除链表的倒数第 N 个结点 | [list/RemoveNthFromEnd.java](src/main/java/list/RemoveNthFromEnd.java) |
| 24 | 两两交换链表中的节点 | [list/SwapPairs.java](src/main/java/list/SwapPairs.java) |
| 25 | K 个一组翻转链表 | [list/ReverseKGroup.java](src/main/java/list/ReverseKGroup.java) |
| 138 | 随机链表的复制 | [list/CopyRandomList.java](src/main/java/list/CopyRandomList.java) |
| 148 | 排序链表 | [list/SortList.java](src/main/java/list/SortList.java) |
| 23 | 合并 K 个升序链表 | [list/MergeKLists.java](src/main/java/list/MergeKLists.java) |
| 146 | LRU 缓存 | [list/LRUCache.java](src/main/java/list/LRUCache.java) |

### 08. 二叉树（15 题）

| 题号 | 题目 | 代码 |
| --- | --- | --- |
| 94 | 二叉树的中序遍历 | [tree/InorderTraversal.java](src/main/java/tree/InorderTraversal.java) |
| 104 | 二叉树的最大深度 | [tree/MaxDepth.java](src/main/java/tree/MaxDepth.java) |
| 226 | 翻转二叉树 | [tree/InvertTree.java](src/main/java/tree/InvertTree.java) |
| 101 | 对称二叉树 | [tree/IsSymmetric.java](src/main/java/tree/IsSymmetric.java) |
| 543 | 二叉树的直径 | [tree/DiameterOfBinaryTree.java](src/main/java/tree/DiameterOfBinaryTree.java) |
| 102 | 二叉树的层序遍历 | [tree/LevelOrder.java](src/main/java/tree/LevelOrder.java) |
| 108 | 将有序数组转换为二叉搜索树 | [tree/SortedArrayToBST.java](src/main/java/tree/SortedArrayToBST.java) |
| 98 | 验证二叉搜索树 | [tree/IsValidBST.java](src/main/java/tree/IsValidBST.java) |
| 230 | 二叉搜索树中第 K 小的元素 | [tree/KthSmallest.java](src/main/java/tree/KthSmallest.java) |
| 199 | 二叉树的右视图 | [tree/RightSideView.java](src/main/java/tree/RightSideView.java) |
| 114 | 二叉树展开为链表 | [tree/Flatten.java](src/main/java/tree/Flatten.java) |
| 105 | 从前序与中序遍历序列构造二叉树 | [tree/BuildTree.java](src/main/java/tree/BuildTree.java) |
| 437 | 路径总和 III | [Hash/PathSum.java](src/main/java/Hash/PathSum.java) |
| 236 | 二叉树的最近公共祖先 | [tree/LowestCommonAncestor.java](src/main/java/tree/LowestCommonAncestor.java) |
| 124 | 二叉树中的最大路径和 | [tree/MaxPathSum.java](src/main/java/tree/MaxPathSum.java) |

### 09. 图论（4 题）

| 题号 | 题目 | 代码 |
| --- | --- | --- |
| 200 | 岛屿数量 | [backtrack/NumIsLands.java](src/main/java/backtrack/NumIsLands.java) |
| 994 | 腐烂的橘子 | [graph/OrangesRotting.java](src/main/java/graph/OrangesRotting.java) |
| 207 | 课程表 | [graph/CanFinish.java](src/main/java/graph/CanFinish.java) |
| 208 | 实现 Trie (前缀树) | [graph/Trie.java](src/main/java/graph/Trie.java) |

### 10. 回溯（8 题）

| 题号 | 题目 | 代码 |
| --- | --- | --- |
| 46 | 全排列 | [backtrack/Permute.java](src/main/java/backtrack/Permute.java) |
| 78 | 子集 | [backtrack/Subsets.java](src/main/java/backtrack/Subsets.java) |
| 17 | 电话号码的字母组合 | [backtrack/LetterCombinations.java](src/main/java/backtrack/LetterCombinations.java) |
| 39 | 组合总和 | [backtrack/CombinationSum.java](src/main/java/backtrack/CombinationSum.java) |
| 22 | 括号生成 | [backtrack/GenerateParenthesis.java](src/main/java/backtrack/GenerateParenthesis.java) |
| 79 | 单词搜索 | [backtrack/Exist.java](src/main/java/backtrack/Exist.java) |
| 131 | 分割回文串 | [backtrack/Partition.java](src/main/java/backtrack/Partition.java) |
| 51 | N 皇后 | [backtrack/SolveNQueens.java](src/main/java/backtrack/SolveNQueens.java) |

### 11. 二分查找（6 题）

| 题号 | 题目 | 代码 |
| --- | --- | --- |
| 35 | 搜索插入位置 | [binarysearch/SearchInsert.java](src/main/java/binarysearch/SearchInsert.java) |
| 74 | 搜索二维矩阵 | [binarysearch/SearchMatrix.java](src/main/java/binarysearch/SearchMatrix.java) |
| 34 | 在排序数组中查找元素的第一个和最后一个位置 | [binarysearch/SearchRange.java](src/main/java/binarysearch/SearchRange.java) |
| 33 | 搜索旋转排序数组 | [binarysearch/SearchRotated.java](src/main/java/binarysearch/SearchRotated.java) |
| 153 | 寻找旋转排序数组中的最小值 | [binarysearch/FindMin.java](src/main/java/binarysearch/FindMin.java) |
| 4 | 寻找两个正序数组的中位数 | [binarysearch/FindMedianSortedArrays.java](src/main/java/binarysearch/FindMedianSortedArrays.java) |

### 12. 栈（5 题）

| 题号 | 题目 | 代码 |
| --- | --- | --- |
| 20 | 有效的括号 | [stack/IsValid.java](src/main/java/stack/IsValid.java) |
| 155 | 最小栈 | [stack/MinStack.java](src/main/java/stack/MinStack.java) |
| 394 | 字符串解码 | [stack/DecodeString.java](src/main/java/stack/DecodeString.java) |
| 739 | 每日温度 | [stack/DailyTemperatures.java](src/main/java/stack/DailyTemperatures.java) |
| 84 | 柱状图中最大的矩形 | [stack/LargestRectangleArea.java](src/main/java/stack/LargestRectangleArea.java) |

### 13. 堆（3 题）

| 题号 | 题目 | 代码 |
| --- | --- | --- |
| 215 | 数组中的第 K 个最大元素 | [priority/FindKthLargest.java](src/main/java/priority/FindKthLargest.java) |
| 347 | 前 K 个高频元素 | [priority/TopKFrequent.java](src/main/java/priority/TopKFrequent.java) |
| 295 | 数据流的中位数 | [priority/MedianFinder.java](src/main/java/priority/MedianFinder.java) |

### 14. 贪心算法（4 题）

| 题号 | 题目 | 代码 |
| --- | --- | --- |
| 121 | 买卖股票的最佳时机 | [dp/MaxProfit.java](src/main/java/dp/MaxProfit.java) |
| 55 | 跳跃游戏 | [greedy/CanJump.java](src/main/java/greedy/CanJump.java) |
| 45 | 跳跃游戏 II | [greedy/Jump.java](src/main/java/greedy/Jump.java) |
| 763 | 划分字母区间 | [greedy/PartitionLabels.java](src/main/java/greedy/PartitionLabels.java) |

### 15. 动态规划（10 题）

| 题号 | 题目 | 代码 |
| --- | --- | --- |
| 70 | 爬楼梯 | [dp/ClimbStairs.java](src/main/java/dp/ClimbStairs.java) |
| 118 | 杨辉三角 | [dp/Generate.java](src/main/java/dp/Generate.java) |
| 198 | 打家劫舍 | [dp/Rob.java](src/main/java/dp/Rob.java) |
| 279 | 完全平方数 | [dp/NumSquares.java](src/main/java/dp/NumSquares.java) |
| 322 | 零钱兑换 | [dp/CoinChange.java](src/main/java/dp/CoinChange.java) |
| 139 | 单词拆分 | [dp/WordBreak.java](src/main/java/dp/WordBreak.java) |
| 300 | 最长递增子序列 | [dp/LengthOfLIS.java](src/main/java/dp/LengthOfLIS.java) |
| 152 | 乘积最大子数组 | [dp/MaxProduct.java](src/main/java/dp/MaxProduct.java) |
| 416 | 分割等和子集 | [dp/CanPartition.java](src/main/java/dp/CanPartition.java) |
| 32 | 最长有效括号 | [dp/LongestValidParentheses.java](src/main/java/dp/LongestValidParentheses.java) |

### 16. 多维动态规划（5 题）

| 题号 | 题目 | 代码 |
| --- | --- | --- |
| 62 | 不同路径 | [dp/UniquePaths.java](src/main/java/dp/UniquePaths.java) |
| 64 | 最小路径和 | [dp/MinPathSum.java](src/main/java/dp/MinPathSum.java) |
| 5 | 最长回文子串 | [dp/LongestPalindrome.java](src/main/java/dp/LongestPalindrome.java) |
| 1143 | 最长公共子序列 | [dp/LongestCommonSubsequence.java](src/main/java/dp/LongestCommonSubsequence.java) |
| 72 | 编辑距离 | [dp/MinDistance.java](src/main/java/dp/MinDistance.java) |

### 17. 技巧（5 题）

| 题号 | 题目 | 代码 |
| --- | --- | --- |
| 136 | 只出现一次的数字 | [trick/SingleNumber.java](src/main/java/trick/SingleNumber.java) |
| 169 | 多数元素 | [trick/MajorityElement.java](src/main/java/trick/MajorityElement.java) |
| 75 | 颜色分类 | [trick/SortColors.java](src/main/java/trick/SortColors.java) |
| 31 | 下一个排列 | [trick/NextPermutation.java](src/main/java/trick/NextPermutation.java) |
| 287 | 寻找重复数 | [trick/FindDuplicate.java](src/main/java/trick/FindDuplicate.java) |

### 附加高频拓展题

| 题号 | 题目 | 代码 |
| --- | --- | --- |
| 122 | 买卖股票的最佳时机 II | [dp/MaxProfitII.java](src/main/java/dp/MaxProfitII.java) |
| 213 | 打家劫舍 II | [dp/Rob2.java](src/main/java/dp/Rob2.java) |
| 406 | 根据身高重建队列 | [greedy/ReconstructQueue.java](src/main/java/greedy/ReconstructQueue.java) |
| 912 | 排序数组 | [other/SortArray.java](src/main/java/other/SortArray.java) |
