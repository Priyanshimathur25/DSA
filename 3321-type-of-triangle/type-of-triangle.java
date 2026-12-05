class Solution {
    public String triangleType(int[] nums) {
        if (nums[0] + nums[1] <= nums[2] || 
            nums[0] + nums[2] <= nums[1] || 
            nums[1] + nums[2] <= nums[0]) {
            return "none";
        }
        Set<Integer> length = new HashSet<>();

        for (int num : nums) {
            length.add(num);
        }
        if(length.size()==3){
            return "scalene";
        }else if(length.size()==2){
            return "isosceles";
        }else{
            return "equilateral";
        }
    }
}