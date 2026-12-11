import java.util.ArrayList;
import java.util.List;

class Solution {
    public int calPoints(String[] operations) {
        List<Integer> ans = new ArrayList<>();
        
        for (String op : operations) {
            int size = ans.size();
            
            if (op.equals("D")) {
                ans.add(2 * ans.get(size - 1));
            } else if (op.equals("C")) {
                ans.remove(size - 1);
            } else if (op.equals("+")) {
                ans.add(ans.get(size - 1) + ans.get(size - 2));
            } else {
                ans.add(Integer.parseInt(op));
            }
        }
        
        int total = 0;
        for (int score : ans) {
            total += score;
        }
        return total;
    }
}
