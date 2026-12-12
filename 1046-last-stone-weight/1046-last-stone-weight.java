class Solution {
    public int lastStoneWeight(int[] stones) {
     PriorityQueue<Integer> pq= new PriorityQueue<>(Collections.reverseOrder());
     int n=0;
     for(int i=0;i<stones.length;i++){
        pq.add(stones[i]);
     }   
     while(pq.size()>1){
     n=pq.poll();
     if(pq.peek()==n){
        pq.poll();
     }
     else{
        pq.add(n-pq.poll());
     }
    }
    if(pq.isEmpty()){
        return 0;
    }
    return pq.peek();
    }
}