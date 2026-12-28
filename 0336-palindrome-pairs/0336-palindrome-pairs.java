import java.util.*;

class Solution {
    public List<List<Integer>> palindromePairs(String[] words) {
        List<List<Integer>> result = new ArrayList<>();
        Map<String, Integer> wordMap = new HashMap<>();

        for (int i = 0; i < words.length; i++) {
            wordMap.put(words[i], i);
        }

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            int len = word.length();

            for (int j = 0; j <= len; j++) {
                String left = word.substring(0, j);
                String right = word.substring(j);

                if (isPalindrome(left)) {
                    String reversedRight = new StringBuilder(right).reverse().toString();
                    Integer k = wordMap.get(reversedRight);
                    if (k != null && k != i) {
                        result.add(Arrays.asList(k, i));
                    }
                }

                if (j != len && isPalindrome(right)) {
                    String reversedLeft = new StringBuilder(left).reverse().toString();
                    Integer k = wordMap.get(reversedLeft);
                    if (k != null && k != i) {
                        result.add(Arrays.asList(i, k));
                    }
                }
            }
        }

        return result;
    }

    private boolean isPalindrome(String s) {
        int lo = 0, hi = s.length() - 1;
        while (lo < hi) {
            if (s.charAt(lo) != s.charAt(hi)) {
                return false;
            }
            lo++;
            hi--;
        }
        return true;
    }
}