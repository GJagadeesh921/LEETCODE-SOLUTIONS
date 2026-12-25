import java.util.*;

class Solution {
    public int flipLights(int n, int presses) {
        int m = Math.min(n, 6);
        Set<Integer> distinctStates = new HashSet<>();

        for (int mask = 0; mask < 16; mask++) {
            boolean b1 = (mask & 1) != 0;
            boolean b2 = (mask & 2) != 0;
            boolean b3 = (mask & 4) != 0;
            boolean b4 = (mask & 8) != 0;

            int k = Integer.bitCount(mask);

            if (presses < k || (presses - k) % 2 != 0) {
                continue;
            }

            int state = 0;
            for (int i = 1; i <= m; i++) {
                int s = 1;
                if (b1) s ^= 1;
                if (b2 && i % 2 == 0) s ^= 1;
                if (b3 && i % 2 == 1) s ^= 1;
                if (b4 && i % 3 == 1) s ^= 1;

                if (s == 1) {
                    state |= (1 << i);
                }
            }

            distinctStates.add(state);
        }

        return distinctStates.size();
    }
}