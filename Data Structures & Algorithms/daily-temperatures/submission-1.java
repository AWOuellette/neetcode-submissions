class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] ans = new int[temperatures.length];
        Deque<int[]> d = new ArrayDeque<>();

        for(int i = 0; i < temperatures.length; i++){
            while(!d.isEmpty() && d.peek()[1] < temperatures[i]){
                int[] temp = d.pop();
                ans[temp[0]] = i - temp[0];
            }
            d.push(new int[]{i,temperatures[i]});
        }

        return ans;
    }
}
