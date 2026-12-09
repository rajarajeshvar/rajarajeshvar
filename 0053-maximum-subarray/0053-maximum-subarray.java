class Solution {
    public int maxSubArray(int[] nums) {
        int sum=nums[0];
        int csum=0;
        for(int i=0;i<nums.length;i++){
            csum=csum+nums[i];
            System.out.println(csum);
            if(csum>sum){
                sum=csum;
            }
            if (csum<0){
                csum=0;
            }
            
            
        }
        return sum;
    }
}