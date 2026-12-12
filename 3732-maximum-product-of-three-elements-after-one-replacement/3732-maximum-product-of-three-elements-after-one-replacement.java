import java.util.*;

class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        long best = Long.MIN_VALUE;

        int[] extremes = {-100000, 100000};

        for (int v : extremes) {
            int[] arr = Arrays.copyOf(nums, n + 1);
            arr[n] = v;
            Arrays.sort(arr);

            int m = arr.length;
            long p1 = (long) arr[m - 1] * arr[m - 2] * arr[m - 3];
            long p2 = (long) arr[m - 1] * arr[0] * arr[1];

            best = Math.max(best, Math.max(p1, p2));
        }

        return best;
    }
}