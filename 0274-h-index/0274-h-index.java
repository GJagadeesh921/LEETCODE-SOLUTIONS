class Solution {
    public int hIndex(int[] citations) {
        int n = citations.length;
        int[] buckets = new int[n + 1];

        for (int c : citations) {
            if (c >= n) {
                buckets[n]++;
            } else {
                buckets[c]++;
            }
        }

        int papersSoFar = 0;
        for (int h = n; h >= 0; h--) {
            papersSoFar += buckets[h];
            if (papersSoFar >= h) {
                return h;
            }
        }

        return 0;
    }
}