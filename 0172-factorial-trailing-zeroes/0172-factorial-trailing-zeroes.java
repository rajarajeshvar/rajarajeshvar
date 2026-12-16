class Solution {
    public int trailingZeroes(int n) {
        int nums=1;
        int count=0;
        if(n<=4){
            return 0;
        }
        while (n >= 5) {
            n = n / 5;
            count += n;
        }
    return count;}
}