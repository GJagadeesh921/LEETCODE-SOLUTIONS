class Solution {
    public int nthSuperUglyNumber(int n, int[] primes) {
        int k = primes.length;
        int[] ugly = new int[n];
        ugly[0] = 1;

        int[] pointers = new int[k];

        for (int i = 1; i < n; i++) {
            long next = Long.MAX_VALUE;

            for (int p = 0; p < k; p++) {
                next = Math.min(next, (long) ugly[pointers[p]] * primes[p]);
            }

            ugly[i] = (int) next;

            for (int p = 0; p < k; p++) {
                if ((long) ugly[pointers[p]] * primes[p] == next) {
                    pointers[p]++;
                }
            }
        }

        return ugly[n - 1];
    }
}