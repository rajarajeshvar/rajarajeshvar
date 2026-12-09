class Solution {
    public int pivotIndex(int[] nums) {
        int pivot=-1;
        int lsum=0;
        int rsum=0;
        for(int i=1;i<nums.length;i++){
            lsum=lsum+nums[i];
        }
        if(lsum==rsum){
                return 0;}
        else{
            rsum=nums[0];
        }
        for(int i=1;i<nums.length;i++){
            lsum=lsum-nums[i];
        
            if(lsum==rsum){
                pivot=i;
                break;
            }
            rsum=rsum+nums[i];
        }
        return pivot;
    }
}