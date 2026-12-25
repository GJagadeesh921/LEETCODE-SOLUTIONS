import java.util.*;

class Solution {
    public int[] maxNumber(int[] nums1, int[] nums2, int k) {
        int m = nums1.length, n = nums2.length;
        int[] best = new int[k];
        Arrays.fill(best, -1);

        for (int i = Math.max(0, k - n); i <= Math.min(k, m); i++) {
            int j = k - i;
            int[] candidate1 = maxSubsequence(nums1, i);
            int[] candidate2 = maxSubsequence(nums2, j);
            int[] merged = merge(candidate1, candidate2);

            if (greater(merged, 0, best, 0)) {
                best = merged;
            }
        }

        return best;
    }

    private int[] maxSubsequence(int[] nums, int length) {
        int[] stack = new int[length];
        int top = -1;
        int toRemove = nums.length - length;

        for (int num : nums) {
            while (top >= 0 && stack[top] < num && toRemove > 0) {
                top--;
                toRemove--;
            }
            if (top < length - 1) {
                stack[++top] = num;
            } else {
                toRemove--;
            }
        }

        return stack;
    }

    private int[] merge(int[] a, int[] b) {
        int[] result = new int[a.length + b.length];
        int i = 0, j = 0, idx = 0;

        while (i < a.length || j < b.length) {
            if (greater(a, i, b, j)) {
                result[idx++] = a[i++];
            } else {
                result[idx++] = b[j++];
            }
        }

        return result;
    }

    private boolean greater(int[] a, int i, int[] b, int j) {
        while (i < a.length && j < b.length && a[i] == b[j]) {
            i++;
            j++;
        }
        if (j == b.length) return true;
        if (i == a.length) return false;
        return a[i] > b[j];
    }
}