import java.util.*;

class Solution {
    private int[] tree;
    private int size;

    public List<Integer> countSmaller(int[] nums) {
        int n = nums.length;
        Integer[] result = new Integer[n];

        int[] sorted = nums.clone();
        Arrays.sort(sorted);

        Map<Integer, Integer> rank = new HashMap<>();
        int idx = 1;
        for (int val : sorted) {
            if (!rank.containsKey(val)) {
                rank.put(val, idx++);
            }
        }

        size = rank.size();
        tree = new int[size + 1];

        for (int i = n - 1; i >= 0; i--) {
            int r = rank.get(nums[i]);
            result[i] = query(r - 1);
            update(r);
        }

        return Arrays.asList(result);
    }

    private void update(int i) {
        for (; i <= size; i += i & (-i)) {
            tree[i]++;
        }
    }

    private int query(int i) {
        int sum = 0;
        for (; i > 0; i -= i & (-i)) {
            sum += tree[i];
        }
        return sum;
    }
}