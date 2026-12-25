class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] ans = new int[temperatures.length];
        Deque<int[]> d = new ArrayDeque<>();
        int[] temp = new int[2];

        for(int i = 0; i < temperatures.length; i++){
            if(d.isEmpty()) d.push(new int[]{i,temperatures[i]});
            else{
                while(!d.isEmpty() && d.peek()[1] < temperatures[i]){
                    temp = d.pop();
                    ans[temp[0]] = i - temp[0];
                }
                d.push(new int[]{i,temperatures[i]});
            }
        }

        return ans;
    }
}
