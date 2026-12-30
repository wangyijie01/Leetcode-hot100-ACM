package priority;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 295. 数据流的中位数
 * 思路：对顶堆：大根堆存较小一半、小根堆存较大一半，保持两堆大小差不超过 1
 *
 * 输入：
 * 5
 * addNum 1
 * addNum 2
 * findMedian
 * addNum 3
 * findMedian
 * 输出：
 * 1.5
 * 2.0
 */
public class MedianFinder {
    private final PriorityQueue<Integer> maxHeap;
    private final PriorityQueue<Integer> minHeap;

    public MedianFinder() {
        maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        minHeap = new PriorityQueue<>();
    }

    public void addNum(int num) {
        if (maxHeap.isEmpty() || num <= maxHeap.peek()) {
            maxHeap.offer(num);
            if (maxHeap.size() > minHeap.size() + 1) {
                minHeap.offer(maxHeap.poll());
            }
        } else {
            minHeap.offer(num);
            if (minHeap.size() > maxHeap.size()) {
                maxHeap.offer(minHeap.poll());
            }
        }
    }

    public double findMedian() {
        if (maxHeap.size() > minHeap.size()) {
            return maxHeap.peek();
        }
        return (maxHeap.peek() + minHeap.peek()) / 2.0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ops = sc.nextInt();
        MedianFinder finder = new MedianFinder();
        for (int i = 0; i < ops; i++) {
            String op = sc.next();
            if ("addNum".equals(op)) {
                finder.addNum(sc.nextInt());
            } else if ("findMedian".equals(op)) {
                System.out.println(finder.findMedian());
            }
        }
        sc.close();
    }
}
