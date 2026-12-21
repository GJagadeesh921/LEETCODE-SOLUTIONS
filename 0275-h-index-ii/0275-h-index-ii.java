class Solution {
    public int hIndex(int[] citations) {
        int n = citations.length;
        int lo = 0, hi = n - 1;

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int papersWithAtLeast = n - mid;

            if (citations[mid] >= papersWithAtLeast) {
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }

        return n - lo;
    }
}