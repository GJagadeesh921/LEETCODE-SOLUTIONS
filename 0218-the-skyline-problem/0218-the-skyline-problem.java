import java.util.*;

class Solution {
    public List<List<Integer>> getSkyline(int[][] buildings) {
        List<int[]> events = new ArrayList<>();

        for (int[] b : buildings) {
            events.add(new int[]{b[0], -b[2], b[1]});
            events.add(new int[]{b[1], b[2], b[1]});
        }

        events.sort((a, b) -> {
            if (a[0] != b[0]) return a[0] - b[0];
            return a[1] - b[1];
        });

        List<List<Integer>> result = new ArrayList<>();
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        maxHeap.offer(new int[]{0, Integer.MAX_VALUE});

        int prevMax = 0;

        for (int[] event : events) {
            int x = event[0], hEnc = event[1], r = event[2];

            if (hEnc < 0) {
                maxHeap.offer(new int[]{-hEnc, r});
            }

            while (maxHeap.size() > 1 && maxHeap.peek()[1] <= x) {
                maxHeap.poll();
            }

            int currentMax = maxHeap.peek()[0];

            if (currentMax != prevMax) {
                result.add(Arrays.asList(x, currentMax));
                prevMax = currentMax;
            }
        }

        return result;
    }
}