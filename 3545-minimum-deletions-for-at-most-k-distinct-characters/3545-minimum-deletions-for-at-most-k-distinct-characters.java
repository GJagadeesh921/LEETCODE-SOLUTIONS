import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        List<Integer> counts = new ArrayList<>();
        for (int f : freq) {
            if (f > 0) {
                counts.add(f);
            }
        }

        Collections.sort(counts);

        int distinct = counts.size();
        int deletions = 0;
        int i = 0;

        while (distinct > k) {
            deletions += counts.get(i);
            i++;
            distinct--;
        }

        return deletions;
    }
}