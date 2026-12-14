class Solution {
    public boolean canAliceWin(int[] nums) {
        int n=nums.length;
        int total=0;
        int alice=0;
        
        for(int i=0;i<n;i++){
            total+=nums[i];
            if(nums[i]>9){
                alice+=nums[i];
            }
        }
        if(total-alice>alice||total-alice<alice){
            return true;
        }else{
            return false;
        }
    }
}