class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int count=0;
        int k=0;
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i],map.getOrDefault(nums[i],0)+1);
            }
            else{
                map.put(nums[i],1);
            }
        }
    System.out.println(map);
    for(int key:map.keySet()){
        if(map.get(key)>count){
            count=map.get(key);
            k=key;
        }

    }
    return k;}
}