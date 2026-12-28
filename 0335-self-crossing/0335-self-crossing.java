class Solution {
    public boolean isSelfCrossing(int[] distance) {
        int n = distance.length;

        for (int i = 3; i < n; i++) {
            // Case 1: current line crosses the line 3 steps ago
            if (distance[i] >= distance[i - 2] && distance[i - 1] <= distance[i - 3]) {
                return true;
            }

            // Case 2: current line overlaps the line 4 steps ago
            if (i >= 4) {
                if (distance[i - 1] == distance[i - 3]
                        && distance[i] + distance[i - 4] >= distance[i - 2]) {
                    return true;
                }
            }

            // Case 3: current line crosses the line 5 steps ago
            if (i >= 5) {
                if (distance[i - 2] >= distance[i - 4]
                        && distance[i] + distance[i - 4] >= distance[i - 2]
                        && distance[i - 1] <= distance[i - 3]
                        && distance[i - 1] + distance[i - 5] >= distance[i - 3]) {
                    return true;
                }
            }
        }

        return false;
    }
}