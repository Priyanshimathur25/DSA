class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int dis = 0;

        for(char c : s.toCharArray()){
            if(freq[c - 'a'] == 0){
                dis++;
            }
            freq[c - 'a']++;
        }
        if(dis <= k){
            return 0;
        }
        Arrays.sort(freq);

        int del = 0;
        int rem = dis - k;

        for(int f : freq){
            if(f > 0){
                del += f;
                rem--;
                if(rem == 0){
                    break;
                }
            }
        }
        return del;
    }
}