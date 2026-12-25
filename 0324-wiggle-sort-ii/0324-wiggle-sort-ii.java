import java.util.*;

class Solution {
    public void wiggleSort(int[] nums) {
        int n = nums.length;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);

        int mid = (n + 1) / 2;
        int smallIdx = mid - 1;
        int largeIdx = n - 1;

        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                nums[i] = sorted[smallIdx--];
            } else {
                nums[i] = sorted[largeIdx--];
            }
        }
    }
}