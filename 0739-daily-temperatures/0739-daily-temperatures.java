class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] ans = new int[n];
        int[] st = new int[n];
        int top = -1;

        for (int i = n - 1; i >= 0; i--) {
            while (top >= 0 && temperatures[st[top]] <= temperatures[i]) {
                top--;
            }

            if (top >= 0) {
                ans[i] = st[top] - i;
            }

            st[++top] = i;
        }

        return ans;
    }
}