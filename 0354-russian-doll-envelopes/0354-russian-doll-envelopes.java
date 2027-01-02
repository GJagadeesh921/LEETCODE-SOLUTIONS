import java.util.*;

class Solution {
    public int maxEnvelopes(int[][] envelopes) {
        Arrays.sort(envelopes, (a, b) -> {
            if (a[0] != b[0]) {
                return a[0] - b[0];
            }
            return b[1] - a[1];
        });

        int[] tails = new int[envelopes.length];
        int size = 0;

        for (int[] envelope : envelopes) {
            int height = envelope[1];
            int lo = 0, hi = size;

            while (lo < hi) {
                int mid = lo + (hi - lo) / 2;
                if (tails[mid] < height) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }

            tails[lo] = height;
            if (lo == size) {
                size++;
            }
        }

        return size;
    }
}