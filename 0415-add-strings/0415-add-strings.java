class Solution {
    public String addStrings(String num1, String num2) {
        int i = num1.length() - 1;
        int j = num2.length() - 1;
        int empty = 0;

        StringBuilder result = new StringBuilder();

        while (i >= 0 || j >= 0 || empty != 0) {
            int sum = empty;
            if (i >= 0)
                sum += num1.charAt(i--) - '0';
            if (j >= 0)
                sum += num2.charAt(j--) - '0';
            result.append(sum % 10);
            empty = sum / 10;
        }
        return result.reverse().toString();
    }
}