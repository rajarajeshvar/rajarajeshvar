class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        long s =(long) nums[n-1]*nums[n-2]*100000;
        s= Math.max(s,(long) nums[0]*nums[1]*100000);
        s= Math.max(s,(long) nums[0]*-100000*nums[n-1]);
        return s;
    }
}