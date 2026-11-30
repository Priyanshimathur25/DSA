class Solution {
    public List<Integer> findLonely(int[] nums) {
        ArrayList<Integer> ans = new ArrayList<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++){
            boolean leftClear = (i == 0) || (nums[i - 1] != nums[i] && nums[i - 1] != nums[i] - 1);
            
            boolean rightClear = (i == nums.length - 1) || (nums[i + 1] != nums[i] && nums[i + 1] != nums[i] + 1);
            
            if (leftClear && rightClear) {
                ans.add(nums[i]);
            }
        }
        return ans;
    }
}