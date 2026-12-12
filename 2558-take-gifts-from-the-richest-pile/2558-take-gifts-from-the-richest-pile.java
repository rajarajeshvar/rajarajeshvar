class Solution {
    public long pickGifts(int[] gifts, int k) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder()); 
        long sum=0;
        for(int i=0;i<gifts.length;i++){
            pq.add(gifts[i]);
        }
        for(int i=0;i<k;i++){
            int n=(int) Math.sqrt(pq.poll());
            pq.add(n);
            
        }
        while(pq.size()>0){
            sum=sum+pq.poll();
        }
        return sum;
    }
}