
class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        int m = mat.length;
        int n = mat[0].length;

        for(int i=0;i<m;i++){
            int count=0;

            for(int j=0;j<n;j++){
                if(mat[i][j]==1)
                    count++;
            }

            pq.add(count * m + i);
        }

        int ans[] = new int[k];

        for(int i=0;i<k;i++){
            ans[i] = pq.poll() % m;
        }

        return ans;
    }
}
