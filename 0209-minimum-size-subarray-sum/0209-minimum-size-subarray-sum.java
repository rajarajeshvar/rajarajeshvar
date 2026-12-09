class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int csum = 0;
        int inc = 0;
        int min = Integer.MAX_VALUE;

        for(int i = 0; i < nums.length; i++) {
            csum += nums[i];
            inc++;

            while(csum >= target) {
                min = Math.min(min, inc);
                csum -= nums[i - inc + 1];
                inc--;
            }
        }

        return min == Integer.MAX_VALUE ? 0 : min;
    }
}