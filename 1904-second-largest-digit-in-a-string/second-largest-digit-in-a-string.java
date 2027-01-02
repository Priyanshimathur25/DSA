class Solution {
    public int secondHighest(String s) {
        int l = -1;
        int l2 = -1;

        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                int d = c - '0';
                if (d > l) {
                    l2 = l;
                    l = d;
                } else if (d < l && d > l2) {
                    l2 = d;
                }
            }
        }

        return l2;
    }
}
