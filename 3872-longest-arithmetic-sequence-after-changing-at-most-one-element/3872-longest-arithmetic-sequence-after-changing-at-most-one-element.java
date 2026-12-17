class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] L = new int[n];
        int[] R = new int[n];

        L[0] = 1;
        if (n > 1) L[1] = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i-1] == nums[i-1] - nums[i-2]) {
                L[i] = L[i-1] + 1;
            } else {
                L[i] = 2;
            }
        }

        R[n-1] = 1;
        if (n > 1) R[n-2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i+1] - nums[i] == nums[i+2] - nums[i+1]) {
                R[i] = R[i+1] + 1;
            } else {
                R[i] = 2;
            }
        }

        int ans = 0;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, L[i]);
        }

        for (int i = 0; i < n; i++) {
            int leftLen = (i - 1 >= 0) ? L[i-1] : 0;
            int rightLen = (i + 1 <= n - 1) ? R[i+1] : 0;

            int candidate = Math.max(leftLen, rightLen) + 1;

            if (leftLen >= 1 && rightLen >= 1) {
                boolean leftFixed = leftLen >= 2;
                boolean rightFixed = rightLen >= 2;
                long leftDiff = leftFixed ? (long)(nums[i-1] - nums[i-2]) : 0;
                long rightDiff = rightFixed ? (long)(nums[i+2] - nums[i+1]) : 0;
                long gapSum = (long) nums[i+1] - (long) nums[i-1];

                if (leftFixed && rightFixed) {
                    if (leftDiff == rightDiff && gapSum == 2 * leftDiff) {
                        candidate = Math.max(candidate, leftLen + rightLen + 1);
                    } else {
                        if (gapSum == 2 * leftDiff) {
                            candidate = Math.max(candidate, leftLen + 2);
                        }
                        if (gapSum == 2 * rightDiff) {
                            candidate = Math.max(candidate, rightLen + 2);
                        }
                    }
                } else if (leftFixed) {
                    if (gapSum == 2 * leftDiff) {
                        candidate = Math.max(candidate, leftLen + 2);
                    }
                } else if (rightFixed) {
                    if (gapSum == 2 * rightDiff) {
                        candidate = Math.max(candidate, rightLen + 2);
                    }
                } else {
                    if (gapSum % 2 == 0) {
                        candidate = Math.max(candidate, 3);
                    }
                }
            }

            ans = Math.max(ans, candidate);
        }

        return ans;
    }
}