class Solution {
    private final String[] below20 = {
        "", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine",
        "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen",
        "Seventeen", "Eighteen", "Nineteen"
    };
    private final String[] tens = {
        "", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
    };
    private final String[] thousands = {"", "Thousand", "Million", "Billion"};

    public String numberToWords(int num) {
        if (num == 0) {
            return "Zero";
        }

        StringBuilder result = new StringBuilder();
        int group = 0;

        while (num > 0) {
            int chunk = num % 1000;
            if (chunk != 0) {
                String chunkWords = helper(chunk);
                String prefix = chunkWords + (thousands[group].isEmpty() ? "" : " " + thousands[group]);
                result.insert(0, prefix + " ");
            }
            num /= 1000;
            group++;
        }

        return result.toString().trim();
    }

    private String helper(int num) {
        if (num == 0) {
            return "";
        } else if (num < 20) {
            return below20[num];
        } else if (num < 100) {
            String rest = helper(num % 10);
            return tens[num / 10] + (rest.isEmpty() ? "" : " " + rest);
        } else {
            String rest = helper(num % 100);
            return below20[num / 100] + " Hundred" + (rest.isEmpty() ? "" : " " + rest);
        }
    }
}