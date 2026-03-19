class Solution {
    public int maxSubArray(int[] nums) {
        int max = nums[0];
        int curr_Max = 0;
        for (int i = 0; i < nums.length; i++) {
            if (curr_Max < 0) {
                curr_Max = 0;
            }
            curr_Max += nums[i];
            if (curr_Max > max) {
                max = curr_Max;
            }
        }
        return max;
    }
}


