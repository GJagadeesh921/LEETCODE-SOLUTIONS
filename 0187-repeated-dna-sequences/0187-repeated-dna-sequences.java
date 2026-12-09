import java.util.*;

class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        List<String> result = new ArrayList<>();
        Map<String, Integer> count = new HashMap<>();

        int n = s.length();
        for (int i = 0; i + 10 <= n; i++) {
            String seq = s.substring(i, i + 10);
            int c = count.getOrDefault(seq, 0) + 1;
            count.put(seq, c);
            if (c == 2) {
                result.add(seq);
            }
        }

        return result;
    }
}