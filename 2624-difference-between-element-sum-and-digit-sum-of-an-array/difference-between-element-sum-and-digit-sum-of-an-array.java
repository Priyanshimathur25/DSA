class Solution {
    public int differenceOfSum(int[] nums) {
        int ele_sum = 0;
        int dig_sum = 0;

        for (int num : nums) {
            ele_sum += num;

            while (num > 0) {
                dig_sum += num % 10;
                num /= 10;
            }
        }

        return Math.abs(ele_sum - dig_sum);
    }
}
