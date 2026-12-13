class Solution {
    public String replaceDigits(String s) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i += 2) {
            char c = s.charAt(i);
            result.append(c);
            if (i + 1 < s.length()) {
                int shift = s.charAt(i + 1) - '0'; 
                char shifted = (char) (c + shift); 
                result.append(shifted);
            }
        }

        return result.toString();
    }
}
