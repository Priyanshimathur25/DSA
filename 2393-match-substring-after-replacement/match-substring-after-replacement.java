class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();

        boolean[][] replace = new boolean[128][128];
        for(char[] map : mappings){
            replace[map[0]][map[1]] = true;
        }

        for(int i = 0; i<= n - m; i++){
            boolean match = true;
            for(int j = 0; j<m; j++){
                char sChar = s.charAt(i + j);
                char subChar = sub.charAt(j);

                if(sChar != subChar && !replace[subChar][sChar]){
                    match = false;
                    break;
                }
            }
            if(match){
                return true;
            }
        }
        return false;
    }
}