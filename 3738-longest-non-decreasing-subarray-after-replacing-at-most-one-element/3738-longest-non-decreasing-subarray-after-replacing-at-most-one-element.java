class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 1) return n;

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        for (int i = 1; i < n; i++) {
            left[i] = (nums[i] >= nums[i - 1]) ? left[i - 1] + 1 : 1;
        }

        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            right[i] = (nums[i] <= nums[i + 1]) ? right[i + 1] + 1 : 1;
        }

        int answer = 0;
        for (int i = 0; i < n; i++) {
            answer = Math.max(answer, left[i]);
        }

        for (int i = 0; i < n; i++) {
            int leftLen = (i > 0) ? left[i - 1] : 0;
            int rightLen = (i < n - 1) ? right[i + 1] : 0;

            int candidate;
            if (i > 0 && i < n - 1) {
                if (nums[i - 1] <= nums[i + 1]) {
                    candidate = leftLen + rightLen + 1;
                } else {
                    candidate = Math.max(leftLen, rightLen) + 1;
                }
            } else {
                candidate = leftLen + rightLen + 1;
            }

            answer = Math.max(answer, candidate);
        }

        return answer;
    }
}