import java.util.*;

class MedianFinder {
    private PriorityQueue<Integer> maxHeapLower;
    private PriorityQueue<Integer> minHeapUpper;

    public MedianFinder() {
        maxHeapLower = new PriorityQueue<>(Collections.reverseOrder());
        minHeapUpper = new PriorityQueue<>();
    }

    public void addNum(int num) {
        if (maxHeapLower.isEmpty() || num <= maxHeapLower.peek()) {
            maxHeapLower.offer(num);
        } else {
            minHeapUpper.offer(num);
        }

        if (maxHeapLower.size() > minHeapUpper.size() + 1) {
            minHeapUpper.offer(maxHeapLower.poll());
        } else if (minHeapUpper.size() > maxHeapLower.size()) {
            maxHeapLower.offer(minHeapUpper.poll());
        }
    }

    public double findMedian() {
        if (maxHeapLower.size() > minHeapUpper.size()) {
            return maxHeapLower.peek();
        }
        return (maxHeapLower.peek() + minHeapUpper.peek()) / 2.0;
    }
}