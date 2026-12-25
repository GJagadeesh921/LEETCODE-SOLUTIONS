class Solution {
    public int countRangeSum(int[] nums, int lower, int upper) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        return mergeSortCount(prefix, 0, n, lower, upper);
    }

    private int mergeSortCount(long[] prefix, int left, int right, int lower, int upper) {
        if (left >= right) {
            return 0;
        }

        int mid = left + (right - left) / 2;
        int count = mergeSortCount(prefix, left, mid, lower, upper)
                + mergeSortCount(prefix, mid + 1, right, lower, upper);

        int lo = mid + 1, hi = mid + 1;
        for (int i = left; i <= mid; i++) {
            while (lo <= right && prefix[lo] - prefix[i] < lower) lo++;
            while (hi <= right && prefix[hi] - prefix[i] <= upper) hi++;
            count += hi - lo;
        }

        long[] merged = new long[right - left + 1];
        int p1 = left, p2 = mid + 1, idx = 0;
        while (p1 <= mid && p2 <= right) {
            if (prefix[p1] <= prefix[p2]) {
                merged[idx++] = prefix[p1++];
            } else {
                merged[idx++] = prefix[p2++];
            }
        }
        while (p1 <= mid) merged[idx++] = prefix[p1++];
        while (p2 <= right) merged[idx++] = prefix[p2++];

        System.arraycopy(merged, 0, prefix, left, merged.length);

        return count;
    }
}