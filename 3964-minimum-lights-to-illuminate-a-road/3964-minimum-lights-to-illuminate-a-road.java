class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int lo = Math.max(0, i - v);
                int hi = Math.min(n - 1, i + v);
                diff[lo]++;
                diff[hi + 1]--;
            }
        }

        int result = 0;
        int runLength = 0;
        int coverage = 0;

        for (int i = 0; i < n; i++) {
            coverage += diff[i];

            if (coverage > 0) {
                result += (runLength + 2) / 3;
                runLength = 0;
            } else {
                runLength++;
            }
        }

        result += (runLength + 2) / 3;

        return result;
    }
}