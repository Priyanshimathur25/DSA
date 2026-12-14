class Solution {
    public int romanToInt(String s) {
       
        int n=s.length();
        int total=0;
        Map<Character,Integer> map= new HashMap<>();
        map.put('I',1);
        map.put('V',5);
        map.put('X',10);
        map.put('L',50);
        map.put('C',100);
        map.put('D',500);
        map.put('M',1000);
        
        for(int i=0;i<n;i++){
            if(i+1<n && map.get(s.charAt(i))<map.get(s.charAt(i+1))){
                total-=map.get(s.charAt(i));
            }else{
                total+=map.get(s.charAt(i));
            }

        }
        return total;
    }
}