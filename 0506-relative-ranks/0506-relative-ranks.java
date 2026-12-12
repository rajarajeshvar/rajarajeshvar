class Solution {
    public String[] findRelativeRanks(int[] score) {
      String[] arr= new String[score.length];
      HashMap<Integer,Integer> map=new HashMap<>();
      PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
      for(int i=0;i<score.length;i++){
        map.put(score[i],i);
        pq.add(score[i]);

      }
      int rank=1;
      while(pq.size()>0){
        int n=pq.poll();
        int index=map.get(n);

            if(rank==1)
                arr[index]="Gold Medal";
            else if(rank==2)
                arr[index]="Silver Medal";
            else if(rank==3)
                arr[index]="Bronze Medal";
            else
                arr[index]=String.valueOf(rank);

            rank++;
      }
      
      

      
    return arr;}
}