class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int sum=nums[0];
        int csum1=0;
        int csum2=0;
        for(int i=0;i<nums.length;i++){
            csum1=csum1+nums[i];
            csum2=csum2+nums[i];
            if(csum1>sum){
                sum=csum1;
            }
            if(-(csum2)>sum){
                sum=-csum2;
            }
            if(csum1<0){
                csum1=0;
            }
            if(csum2>0){
                csum2=0;
            }
        
        }
    return sum;    
    }
}