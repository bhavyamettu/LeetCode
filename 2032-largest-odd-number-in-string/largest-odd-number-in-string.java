class Solution {
    public String largestOddNumber(String s) {
        int i = s.length() - 1;

        while(i >= 0) {
            int r = s.charAt(i) - '0';

            if(r % 2 != 0) {
                break;
            } else {
                i--;
            }
        }

        return s.substring(0, i + 1);
    }
}