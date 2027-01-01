class Solution {
    public String reverseVowels(String s) {
        char[] chars = s.toCharArray();
        int lo = 0, hi = chars.length - 1;

        while (lo < hi) {
            while (lo < hi && !isVowel(chars[lo])) {
                lo++;
            }
            while (lo < hi && !isVowel(chars[hi])) {
                hi--;
            }

            if (lo < hi) {
                char temp = chars[lo];
                chars[lo] = chars[hi];
                chars[hi] = temp;
                lo++;
                hi--;
            }
        }

        return new String(chars);
    }

    private boolean isVowel(char c) {
        c = Character.toLowerCase(c);
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }
}