class Solution {
    public String reverseWords(String s) {
        String[] s_split = s.split(" ");
        
        for (int i = 0; i < s_split.length; i++) {
            char[] chars = s_split[i].toCharArray();
            int j = 0;
            int k = chars.length - 1;
            
            while (j < k) {
                char temp = chars[j];
                chars[j] = chars[k];
                chars[k] = temp;
                j++;
                k--;
            }
            
            s_split[i] = new String(chars);
        }
        
        return String.join(" ", s_split);
    }
}
