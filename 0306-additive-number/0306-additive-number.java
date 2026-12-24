import java.math.BigInteger;

class Solution {
    public boolean isAdditiveNumber(String num) {
        int n = num.length();

        for (int i = 1; i <= n - 2; i++) {
            if (i > 1 && num.charAt(0) == '0') break;

            for (int j = i + 1; j <= n - 1; j++) {
                if (j - i > 1 && num.charAt(i) == '0') break;

                String first = num.substring(0, i);
                String second = num.substring(i, j);

                if (checkValid(first, second, num, j)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean checkValid(String first, String second, String num, int start) {
        if (start == num.length()) {
            return false;
        }

        BigInteger a = new BigInteger(first);
        BigInteger b = new BigInteger(second);

        while (start < num.length()) {
            BigInteger sum = a.add(b);
            String sumStr = sum.toString();

            if (!num.startsWith(sumStr, start)) {
                return false;
            }

            start += sumStr.length();
            a = b;
            b = sum;
        }

        return true;
    }
}